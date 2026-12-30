package it.lollo.lollotrek;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/** Registra le posizioni anche a schermo spento e le mette in un file che la pagina rilegge. */
public class GpsService extends Service implements LocationListener {
    private static final String CANALE = "registrazione";
    private static final int NOTIFICA = 1;
    static final Object BLOCCO = new Object();

    private LocationManager posizioni;
    private PowerManager.WakeLock sveglia;
    private int punti;

    // Avviso «sei in macchina?»: la pagina dice la velocità limite in m/s (0 = spento).
    static volatile double sogliaAuto = 0;
    private static final String CANALE_AUTO = "auto";
    private static final int NOTIFICA_AUTO = 2;
    private final java.util.ArrayDeque<Location> recenti = new java.util.ArrayDeque<>();
    private long ultimoAvviso, ultimoVeloce;

    // Avviso «segnale perso», anche a schermo spento.
    static volatile boolean avvisaSegnale = true;
    static volatile long ultimoSegnale = 0;          // ultima posizione (o avvio del servizio)
    private static final String CANALE_SEGNALE = "segnale";
    private static final int NOTIFICA_SEGNALE = 3;
    private boolean maiVisto = true, segnalePerso;
    private final Handler orologio = new Handler(Looper.getMainLooper());
    private final Runnable controllaSegnale = new Runnable() {
        @Override
        public void run() {
            long muto = (SystemClock.elapsedRealtime() - ultimoSegnale) / 1000;
            if (avvisaSegnale && !segnalePerso && muto > (maiVisto ? 120 : 60)) {
                segnalePerso = true;
                avvisaPerso();
            }
            orologio.postDelayed(this, 10000);
        }
    };

    private void avvisaPerso() {
        NotificationManager nm = getSystemService(NotificationManager.class);
        NotificationChannel c = new NotificationChannel(CANALE_SEGNALE, "Segnale GPS perso", NotificationManager.IMPORTANCE_HIGH);
        c.enableVibration(true);
        nm.createNotificationChannel(c);
        PendingIntent apri = PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
                PendingIntent.FLAG_IMMUTABLE);
        nm.notify(NOTIFICA_SEGNALE, new Notification.Builder(this, CANALE_SEGNALE)
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setContentTitle("Segnale GPS perso")
                .setContentText("La traccia non sta crescendo: apri LolloTrek")
                .setContentIntent(apri)
                .setAutoCancel(true)
                .build());
    }

    static File file(android.content.Context c) {
        return new File(c.getFilesDir(), "posizioni.jsonl");
    }

    // Tutto ciò che sta prima di «letto» nel file ha orario fino a «lettoFino»: non serve rileggerlo.
    private static long letto = 0, lettoFino = 0;

    /** Posizioni con orario successivo a «dopo» (ms), al massimo 500 per volta. */
    static String leggi(android.content.Context c, long dopo) {
        synchronized (BLOCCO) {
            return leggi(file(c), dopo);
        }
    }

    private static String leggi(File f, long dopo) {
        StringBuilder out = new StringBuilder("[");
        long inizio = dopo >= lettoFino && letto <= f.length() ? letto : 0;
        int n = 0;
        if (f.exists()) {
            try (FileInputStream in = new FileInputStream(f)) {
                in.getChannel().position(inizio);
                BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
                String riga;
                while (n < 500 && (riga = r.readLine()) != null) {
                    long t = orario(riga);
                    if (t > dopo) {
                        if (n++ > 0) out.append(',');
                        out.append(riga);
                    } else if (n == 0) {
                        inizio += riga.length() + 1;      // righe solo ASCII, chiuse da \n
                    }
                }
                letto = Math.min(inizio, f.length());
                lettoFino = dopo;
            } catch (IOException ignored) {
                // file illeggibile: si restituisce quanto letto
            }
        }
        return out.append(']').toString();
    }

    /** Orario della riga {"t":<orario>,...}; -1 se la riga è rovinata. */
    private static long orario(String riga) {
        int virgola = riga.indexOf(',');
        if (virgola < 6 || !riga.endsWith("}") || riga.indexOf('{', 1) > 0) return -1;
        try {
            return Long.parseLong(riga.substring(5, virgola));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void svuota(android.content.Context c) {
        synchronized (BLOCCO) {
            //noinspection ResultOfMethodCallIgnored
            file(c).delete();
            letto = 0;
            lettoFino = 0;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        NotificationManager nm = getSystemService(NotificationManager.class);
        nm.createNotificationChannel(new NotificationChannel(CANALE, "Registrazione GPS", NotificationManager.IMPORTANCE_LOW));
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        try {
            startForeground(NOTIFICA, notifica(), ServiceInfo.FOREGROUND_SERVICE_TYPE_LOCATION);
            if (posizioni == null) {
                posizioni = getSystemService(LocationManager.class);
                posizioni.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 0f, this, Looper.getMainLooper());
                sveglia = getSystemService(PowerManager.class).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "LolloGpx:gps");
                sveglia.acquire(24 * 60 * 60 * 1000L);
                ultimoSegnale = SystemClock.elapsedRealtime();
                orologio.postDelayed(controllaSegnale, 10000);
            }
        } catch (SecurityException | IllegalArgumentException e) {
            stopSelf();
        }
        return START_STICKY;
    }

    private Notification notifica() {
        PendingIntent apri = PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
                PendingIntent.FLAG_IMMUTABLE);
        return new Notification.Builder(this, CANALE)
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setContentTitle("LolloTrek sta registrando")
                .setContentText(punti == 0 ? "In attesa del GPS" : punti + " posizioni ricevute")
                .setContentIntent(apri)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .build();
    }

    @Override
    public void onLocationChanged(Location l) {
        String riga = String.format(Locale.US, "{\"t\":%d,\"lat\":%.7f,\"lon\":%.7f,\"ele\":%s,\"acc\":%.1f,\"speed\":%s,\"heading\":%s}\n",
                l.getTime(), l.getLatitude(), l.getLongitude(),
                l.hasAltitude() ? String.format(Locale.US, "%.1f", l.getAltitude()) : "null",
                l.hasAccuracy() ? l.getAccuracy() : 999f,
                l.hasSpeed() ? String.format(Locale.US, "%.2f", l.getSpeed()) : "null",
                l.hasBearing() ? String.format(Locale.US, "%.1f", l.getBearing()) : "null");
        synchronized (BLOCCO) {
            try (FileOutputStream o = new FileOutputStream(file(this), true)) {
                o.write(riga.getBytes(StandardCharsets.UTF_8));
            } catch (IOException ignored) {
                return;
            }
        }
        ultimoSegnale = SystemClock.elapsedRealtime();
        maiVisto = false;
        if (segnalePerso) {
            segnalePerso = false;
            getSystemService(NotificationManager.class).cancel(NOTIFICA_SEGNALE);
        }
        controllaAuto(l);
        if (++punti % 10 == 1) getSystemService(NotificationManager.class).notify(NOTIFICA, notifica());
    }

    /** Se per un minuto si va più forte del limite, avvisa anche a schermo spento. */
    private void controllaAuto(Location l) {
        double soglia = sogliaAuto;
        if (soglia <= 0 || !l.hasAccuracy() || l.getAccuracy() > 50) return;
        recenti.addLast(l);
        while (recenti.size() > 1 && l.getTime() - recenti.peekFirst().getTime() > 90000) recenti.removeFirst();
        Location primo = recenti.peekFirst();
        double secondi = (l.getTime() - primo.getTime()) / 1000.0;
        if (secondi < 60) return;
        double metri = primo.distanceTo(l);
        if (metri < 200 || metri / secondi < soglia) return;
        // Veloce per almeno tre quarti del minuto: un breve tratto di corsa non basta.
        Location prec = null;
        double veloci = 0;
        for (Location p : recenti) {
            if (prec != null) {
                double dt = (p.getTime() - prec.getTime()) / 1000.0;
                if (dt > 0 && prec.distanceTo(p) / dt >= soglia) veloci += dt;
            }
            prec = p;
        }
        if (veloci < secondi * 0.75) return;
        // Un solo avviso per viaggio: si riparte dopo cinque minuti più lenti.
        boolean nuovo = l.getTime() - ultimoVeloce > 300000;
        ultimoVeloce = l.getTime();
        if (!nuovo || l.getTime() - ultimoAvviso < 600000) return;
        ultimoAvviso = l.getTime();
        NotificationManager nm = getSystemService(NotificationManager.class);
        NotificationChannel c = new NotificationChannel(CANALE_AUTO, "Sei in macchina?", NotificationManager.IMPORTANCE_HIGH);
        c.enableVibration(true);
        nm.createNotificationChannel(c);
        PendingIntent apri = PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
                PendingIntent.FLAG_IMMUTABLE);
        nm.notify(NOTIFICA_AUTO, new Notification.Builder(this, CANALE_AUTO)
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setContentTitle("Sei in macchina?")
                .setContentText("La registrazione è ancora accesa: apri LolloTrek")
                .setContentIntent(apri)
                .setAutoCancel(true)
                .build());
    }

    // Richiesti dalle versioni di Android precedenti alla 11.
    @Override public void onStatusChanged(String provider, int status, Bundle extras) { }
    @Override public void onProviderEnabled(String provider) { }
    @Override public void onProviderDisabled(String provider) { }

    @Override
    public void onDestroy() {
        orologio.removeCallbacks(controllaSegnale);
        ultimoSegnale = 0;
        getSystemService(NotificationManager.class).cancel(NOTIFICA_SEGNALE);
        getSystemService(NotificationManager.class).cancel(NOTIFICA_AUTO);
        if (posizioni != null) posizioni.removeUpdates(this);
        if (sveglia != null && sveglia.isHeld()) sveglia.release();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
