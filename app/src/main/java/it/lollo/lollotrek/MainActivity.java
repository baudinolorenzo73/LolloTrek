package it.lollo.lollotrek;

import android.Manifest;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Insets;
import android.location.LocationManager;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationListener;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.webkit.WebViewAssetLoader;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final String PAGINA = "https://appassets.androidplatform.net/assets/www/index.html";
    private static final int RICHIESTA_PERMESSI = 1;
    private static final int RICHIESTA_FILE = 2;

    private WebView web;
    private ValueCallback<Uri[]> sceltaFile;
    private Uri fotoScattata;
    private Uri fileInScrittura;
    private OutputStream uscita;

    // Controllo GPS: satelliti e precisione, solo mentre la schermata è aperta.
    private boolean gnssAttivo;
    private long gnssInizio;
    private volatile int gnssVisibili, gnssUsati;
    private volatile float gnssSegnale;
    private volatile Location gnssUltima;

    private final GnssStatus.Callback gnssSatelliti = new GnssStatus.Callback() {
        @Override
        public void onSatelliteStatusChanged(GnssStatus s) {
            int visti = 0, usati = 0;
            float[] segnali = new float[s.getSatelliteCount()];
            for (int i = 0; i < segnali.length; i++) {
                float forza = s.getCn0DbHz(i);
                if (forza <= 0) continue;          // elencato ma non ricevuto
                segnali[visti++] = forza;
                if (s.usedInFix(i)) usati++;
            }
            Arrays.sort(segnali);
            float somma = 0;
            int n = Math.min(4, visti);
            for (int i = 0; i < n; i++) somma += segnali[segnali.length - 1 - i];
            gnssVisibili = visti;
            gnssUsati = usati;
            gnssSegnale = n == 0 ? 0 : somma / n;  // media dei quattro segnali più forti
        }
    };

    private final LocationListener gnssPosizione = new LocationListener() {
        @Override public void onLocationChanged(Location l) { gnssUltima = l; }
        @Override public void onStatusChanged(String provider, int status, Bundle extras) { }
        @Override public void onProviderEnabled(String provider) { }
        @Override public void onProviderDisabled(String provider) { }
    };

    @SuppressWarnings("deprecation")
    private void gnssParti() {
        if (gnssAttivo || !haPosizione()) return;
        LocationManager lm = getSystemService(LocationManager.class);
        gnssVisibili = gnssUsati = 0;
        gnssSegnale = 0;
        gnssUltima = null;
        gnssInizio = SystemClock.elapsedRealtime();
        try {
            lm.registerGnssStatusCallback(gnssSatelliti, new Handler(Looper.getMainLooper()));
            lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000L, 0f, gnssPosizione, Looper.getMainLooper());
            gnssAttivo = true;
        } catch (SecurityException | IllegalArgumentException e) {
            lm.unregisterGnssStatusCallback(gnssSatelliti);
        }
    }

    private void gnssSmetti() {
        if (!gnssAttivo) return;
        LocationManager lm = getSystemService(LocationManager.class);
        lm.unregisterGnssStatusCallback(gnssSatelliti);
        lm.removeUpdates(gnssPosizione);
        gnssAttivo = false;
    }

    @Override
    protected void onStop() {
        super.onStop();
        gnssSmetti();
    }

    @Override
    protected void onCreate(Bundle stato) {
        super.onCreate(stato);
        FrameLayout base = new FrameLayout(this);
        base.setBackgroundColor(0xFF10231C);
        web = new WebView(this);
        base.addView(web);
        setContentView(base);
        // Android 15: il contenuto non deve finire sotto la barra di stato o i tasti di sistema.
        if (Build.VERSION.SDK_INT >= 30) {
            base.setOnApplyWindowInsetsListener((v, insets) -> {
                Insets i = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.ime() | WindowInsets.Type.displayCutout());
                v.setPadding(i.left, i.top, i.right, i.bottom);
                return WindowInsets.CONSUMED;
            });
        }

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setGeolocationEnabled(true);
        s.setAllowFileAccess(false);
        s.setUserAgentString(s.getUserAgentString() + " LolloGpx-Android/1.0");

        WebViewAssetLoader assets = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();
        // Solo nell'APK di prova: permette di controllare la pagina dal PC con il cavo.
        if ((getApplicationInfo().flags & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        web.addJavascriptInterface(new Ponte(), "AndroidApp");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
                return assets.shouldInterceptRequest(r.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                if ("appassets.androidplatform.net".equals(r.getUrl().getHost())) return false;
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl()));
                } catch (Exception e) {
                    avvisa("Nessuna app può aprire questo collegamento");
                }
                return true;
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onGeolocationPermissionsShowPrompt(String origine, GeolocationPermissions.Callback cb) {
                cb.invoke(origine, haPosizione() && origine.startsWith("https://appassets.androidplatform.net"), false);
            }

            @Override
            public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p) {
                if (sceltaFile != null) sceltaFile.onReceiveValue(null);
                sceltaFile = cb;
                fotoScattata = null;
                boolean immagini = false;
                for (String tipo : p.getAcceptTypes()) if (tipo.startsWith("image/")) immagini = true;
                // Foto: si apre la fotocamera; lo scatto resta anche in Pictures/LolloGpx.
                if (immagini && p.isCaptureEnabled()) {
                    try {
                        ContentValues val = new ContentValues();
                        val.put(MediaStore.MediaColumns.DISPLAY_NAME, "LolloGpx-" + System.currentTimeMillis() + ".jpg");
                        val.put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg");
                        val.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/LolloGpx");
                        fotoScattata = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, val);
                        Intent scatta = new Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                                .putExtra(MediaStore.EXTRA_OUTPUT, fotoScattata)
                                .addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION | Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        scatta.setClipData(android.content.ClipData.newRawUri("foto", fotoScattata));
                        startActivityForResult(scatta, RICHIESTA_FILE);
                        return true;
                    } catch (Exception e) {
                        togliFotoVuota();
                        sceltaFile = null;
                        avvisa("Non riesco ad aprire la fotocamera");
                        return false;
                    }
                }
                // Tutti i tipi: Android spesso non riconosce l'estensione .gpx
                Intent scegli = new Intent(Intent.ACTION_OPEN_DOCUMENT)
                        .addCategory(Intent.CATEGORY_OPENABLE)
                        .setType(immagini ? "image/*" : "*/*")
                        .putExtra(Intent.EXTRA_ALLOW_MULTIPLE, p.getMode() == FileChooserParams.MODE_OPEN_MULTIPLE);
                try {
                    startActivityForResult(scegli, RICHIESTA_FILE);
                } catch (Exception e) {
                    sceltaFile = null;
                    return false;
                }
                return true;
            }
        });

        // Da Android 13 il gesto Indietro arriva da qui.
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::indietro);
        }
        chiediPermessi();
        web.loadUrl(PAGINA);
    }

    private boolean haPosizione() {
        return checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
    }

    private void chiediPermessi() {
        List<String> mancanti = new ArrayList<>();
        if (!haPosizione()) {
            mancanti.add(Manifest.permission.ACCESS_FINE_LOCATION);
            mancanti.add(Manifest.permission.ACCESS_COARSE_LOCATION);
        }
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            mancanti.add(Manifest.permission.POST_NOTIFICATIONS);
        }
        if (!mancanti.isEmpty()) requestPermissions(mancanti.toArray(new String[0]), RICHIESTA_PERMESSI);
    }

    @Override
    protected void onActivityResult(int richiesta, int esito, Intent dati) {
        if (richiesta != RICHIESTA_FILE || sceltaFile == null) return;
        Uri[] scelti = null;
        if (fotoScattata != null) {
            if (esito == RESULT_OK) {
                scelti = new Uri[]{fotoScattata};
                fotoScattata = null;
            } else togliFotoVuota();
            sceltaFile.onReceiveValue(scelti);
            sceltaFile = null;
            return;
        }
        if (esito == RESULT_OK && dati != null) {
            if (dati.getClipData() != null) {
                scelti = new Uri[dati.getClipData().getItemCount()];
                for (int i = 0; i < scelti.length; i++) scelti[i] = dati.getClipData().getItemAt(i).getUri();
            } else if (dati.getData() != null) {
                scelti = new Uri[]{dati.getData()};
            }
        }
        sceltaFile.onReceiveValue(scelti);
        sceltaFile = null;
    }

    private void togliFotoVuota() {
        if (fotoScattata != null) getContentResolver().delete(fotoScattata, null, null);
        fotoScattata = null;
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        indietro();
    }

    private void indietro() {
        // Indietro chiude il menu; se è già chiuso l'app va in secondo piano senza chiudersi.
        web.evaluateJavascript("window.indietroAndroid ? window.indietroAndroid() : false", r -> {
            if (!"true".equals(r)) moveTaskToBack(true);
        });
    }

    private void avvisa(String testo) {
        runOnUiThread(() -> Toast.makeText(this, testo, Toast.LENGTH_LONG).show());
    }

    /** Funzioni richiamabili dalla pagina. */
    private class Ponte {
        @JavascriptInterface
        public boolean gpsAvvia() {
            if (!haPosizione()) {
                runOnUiThread(MainActivity.this::chiediPermessi);
                avvisa("Consenti la posizione precisa, poi riprova");
                return false;
            }
            if (!getSystemService(LocationManager.class).isProviderEnabled(LocationManager.GPS_PROVIDER)) {
                avvisa("Il GPS del telefono è spento");
                return false;
            }
            try {
                startForegroundService(new Intent(MainActivity.this, GpsService.class));
            } catch (Exception e) {
                avvisa("Non riesco ad avviare la registrazione");
                return false;
            }
            return true;
        }

        @JavascriptInterface
        public void avvisoAuto(String soglia) {
            try {
                GpsService.sogliaAuto = Double.parseDouble(soglia);
            } catch (NumberFormatException e) {
                GpsService.sogliaAuto = 0;
            }
        }

        @JavascriptInterface
        public boolean gnssAvvia() {
            if (!haPosizione()) {
                runOnUiThread(MainActivity.this::chiediPermessi);
                return false;
            }
            runOnUiThread(MainActivity.this::gnssParti);
            return true;
        }

        @JavascriptInterface
        public void gnssFerma() {
            runOnUiThread(MainActivity.this::gnssSmetti);
        }

        @JavascriptInterface
        public String gnssStato() {
            Location l = gnssUltima;
            long eta = l == null ? -1 : (SystemClock.elapsedRealtimeNanos() - l.getElapsedRealtimeNanos()) / 1000000000L;
            return String.format(Locale.US, "{\"attivo\":%b,\"visibili\":%d,\"usati\":%d,\"segnale\":%.1f,\"precisione\":%.1f,\"eta\":%d,\"secondi\":%d}",
                    gnssAttivo, gnssVisibili, gnssUsati, gnssSegnale,
                    l != null && l.hasAccuracy() ? l.getAccuracy() : -1f, eta,
                    (SystemClock.elapsedRealtime() - gnssInizio) / 1000);
        }

        /** Impostazioni del telefono che possono fermare o rallentare il GPS. */
        @JavascriptInterface
        public String controlliGps() {
            PowerManager pm = getSystemService(PowerManager.class);
            return "{\"posizione\":" + getSystemService(LocationManager.class).isProviderEnabled(LocationManager.GPS_PROVIDER)
                    + ",\"risparmio\":" + pm.isPowerSaveMode()
                    + ",\"ottimizza\":" + !pm.isIgnoringBatteryOptimizations(getPackageName())
                    + ",\"ora\":" + (Settings.Global.getInt(getContentResolver(), Settings.Global.AUTO_TIME, 1) != 0) + "}";
        }

        @JavascriptInterface
        public void apriImpostazioni(String quale) {
            String azione = "posizione".equals(quale) ? Settings.ACTION_LOCATION_SOURCE_SETTINGS
                    : "risparmio".equals(quale) ? Settings.ACTION_BATTERY_SAVER_SETTINGS
                    : "ottimizza".equals(quale) ? Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS
                    : Settings.ACTION_DATE_SETTINGS;
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(azione));
                } catch (Exception e) {
                    avvisa("Apri tu le impostazioni del telefono");
                }
            });
        }

        /** Chiede ad Android i dati di assistenza. Non cancella niente. */
        @JavascriptInterface
        public String agpsAggiorna() {
            ConnectivityManager cm = getSystemService(ConnectivityManager.class);
            Network n = cm.getActiveNetwork();
            NetworkCapabilities nc = n == null ? null : cm.getNetworkCapabilities(n);
            if (nc == null || !nc.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)) {
                return "Serve la connessione a Internet.";
            }
            try {
                LocationManager lm = getSystemService(LocationManager.class);
                boolean ora = lm.sendExtraCommand(LocationManager.GPS_PROVIDER, "force_time_injection", null);
                boolean dati = lm.sendExtraCommand(LocationManager.GPS_PROVIDER,
                        Build.VERSION.SDK_INT >= 29 ? "force_psds_injection" : "force_xtra_injection", null);
                return ora || dati ? "Richiesta inviata. Android non dice quando ha finito: aspetta un minuto."
                        : "Il telefono non ha accettato la richiesta.";
            } catch (RuntimeException e) {
                return "Il telefono non permette questo comando.";
            }
        }

        @JavascriptInterface
        public void avvisoSegnale(boolean acceso) {
            GpsService.avvisaSegnale = acceso;
        }

        /** Secondi senza posizione durante la registrazione; -1 se il servizio è fermo. */
        @JavascriptInterface
        public long gpsSilenzio() {
            long da = GpsService.ultimoSegnale;
            return da == 0 ? -1 : (SystemClock.elapsedRealtime() - da) / 1000;
        }

        @JavascriptInterface
        public void gpsFerma() {
            stopService(new Intent(MainActivity.this, GpsService.class));
            GpsService.svuota(MainActivity.this);
        }

        @JavascriptInterface
        public String gpsLeggi(String dopo) {
            try {
                return GpsService.leggi(MainActivity.this, Long.parseLong(dopo));
            } catch (NumberFormatException e) {
                return "[]";
            }
        }

        /** Chiede una sola volta di non far chiudere l'app dal risparmio batteria. */
        @JavascriptInterface
        public void batteria() {
            if (getSystemService(PowerManager.class).isIgnoringBatteryOptimizations(getPackageName())) return;
            if (getPreferences(MODE_PRIVATE).getBoolean("batteriaChiesta", false)) return;
            getPreferences(MODE_PRIVATE).edit().putBoolean("batteriaChiesta", true).apply();
            runOnUiThread(() -> {
                try {
                    startActivity(new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                            Uri.parse("package:" + getPackageName())));
                } catch (Exception ignored) {
                    // il telefono non offre questa schermata
                }
            });
        }

        @JavascriptInterface
        public void schermoAcceso(boolean acceso) {
            runOnUiThread(() -> {
                if (acceso) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            });
        }

        private String tipoSalvato;
        private android.net.Uri ultimoSalvato;

        /** Apre «Condividi» con l'ultimo file salvato (volantino o mappa). */
        @JavascriptInterface
        public void condividiUltimo() {
            final android.net.Uri uri = ultimoSalvato;
            final String tipo = tipoSalvato;
            if (uri == null) return;
            runOnUiThread(() -> {
                Intent invia = new Intent(Intent.ACTION_SEND).setType(tipo)
                        .putExtra(Intent.EXTRA_STREAM, uri)
                        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                invia.setClipData(android.content.ClipData.newRawUri("file", uri));
                try {
                    startActivity(Intent.createChooser(invia, "Condividi"));
                } catch (Exception e) {
                    avvisa("Condivisione non riuscita");
                }
            });
        }

        @JavascriptInterface
        public boolean fileInizia(String nome) {
            ultimoSalvato = null;
            ContentValues v = new ContentValues();
            v.put(MediaStore.MediaColumns.DISPLAY_NAME, nome.replaceAll("[\\\\/:*?\"<>|]", "_"));
            String tipo = nome.endsWith(".png") ? "image/png" : nome.endsWith(".pdf") ? "application/pdf" : "application/octet-stream";
            v.put(MediaStore.MediaColumns.MIME_TYPE, tipo);
            tipoSalvato = tipo;
            v.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/LolloGpx");
            ContentResolver r = getContentResolver();
            try {
                fileInScrittura = r.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
                uscita = r.openOutputStream(fileInScrittura);
                return uscita != null;
            } catch (Exception e) {
                avvisa("Salvataggio non riuscito");
                return false;
            }
        }

        @JavascriptInterface
        public boolean fileAggiungi(String base64) {
            try {
                uscita.write(Base64.decode(base64, Base64.DEFAULT));
                return true;
            } catch (IOException | RuntimeException e) {
                avvisa("Salvataggio non riuscito: spazio esaurito?");
                return false;
            }
        }

        @JavascriptInterface
        public void fileFine(boolean riuscito) {
            try {
                if (uscita != null) uscita.close();
                if (!riuscito && fileInScrittura != null) getContentResolver().delete(fileInScrittura, null, null);
                else if (riuscito) {
                    ultimoSalvato = fileInScrittura;
                    avvisa("Salvato in Download/LolloGpx");
                }
            } catch (IOException e) {
                avvisa("Salvataggio non riuscito");
            }
            uscita = null;
            fileInScrittura = null;
        }
    }
}
