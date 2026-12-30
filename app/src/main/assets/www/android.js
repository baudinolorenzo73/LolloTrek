/* Parte Android di LolloTrek (by Lollo ®2026): caricata solo nell'APK. */
(function () {
  'use strict';
  const APP = window.AndroidApp;
  if (!APP) return;

  /* ---------- registrazione con il GPS del servizio Android ---------- */
  let timer = null, draining = false;

  // Passa alla registrazione le posizioni raccolte dal servizio, anche quelle a schermo spento.
  function drain() {
    if (draining || REC20.state !== 'recording') return;
    draining = true;
    const animate = REC20.follow;
    try {
      for (;;) {
        const after = REC20.lastFix ? REC20.lastFix.time : REC20.startedAt - 60000;
        const list = JSON.parse(APP.gpsLeggi(String(Math.floor(after))));
        if (!list.length) break;
        // Con tante posizioni arretrate la mappa si sposta solo alla fine.
        if (list.length > 5) REC20.follow = false;
        for (const p of list) {
          onPosition20({ timestamp: p.t, coords: { latitude: p.lat, longitude: p.lon, altitude: p.ele, accuracy: p.acc, altitudeAccuracy: null, speed: p.speed, heading: p.heading } });
        }
        if (!REC20.lastFix || REC20.lastFix.time <= after) break;
      }
    } finally {
      if (REC20.follow !== animate) {
        REC20.follow = animate;
        if (animate && REC20.lastFix) map.panTo([REC20.lastFix.lat, REC20.lastFix.lon], { animate: false });
      }
      draining = false;
    }
  }

  startWatch20 = function () {
    if (!APP.gpsAvvia()) return false;
    REC20.watchId = 'android';
    clearInterval(timer);
    timer = setInterval(drain, 1000);
    setTimeout(() => APP.batteria(), 1500);
    return true;
  };
  stopWatch20 = function () {
    // Senza una sessione aperta non si tocca il file: potrebbe servire al recupero.
    if (REC20.watchId === null) return;
    REC20.watchId = null;
    clearInterval(timer);
    APP.gpsFerma();
  };

  // Prima di pausa e stop si leggono le ultime posizioni.
  const pause = pauseRecording20, stop = stopRecording20;
  pauseRecording20 = function () { drain(); pause(); };
  stopRecording20 = function () { drain(); stop(); };
  ['recordPause20', 'livePause20'].forEach(id => { if ($(id)) $(id).onclick = () => pauseRecording20(); });
  ['recordStop20', 'liveStop20'].forEach(id => { if ($(id)) $(id).onclick = () => stopRecording20(); });
  document.addEventListener('visibilitychange', () => { if (!document.hidden) drain(); });

  /* ---------- recupero: il servizio continua anche se la pagina è stata chiusa ---------- */
  // Carica la bozza e aggiunge le posizioni arrivate dopo. Lascia la registrazione in pausa.
  function recupera() {
    const d = REC20.draft;
    loadDraftIntoRec20(d);
    REC20.draft = null;
    $('recordRecovery20').style.display = 'none';
    if (d.state !== 'recording') return 0;
    const prima = REC20.accepted, seg = REC20.segments[REC20.segments.length - 1], p = seg && seg[seg.length - 1];
    if (p && p[3] && p[3].time) {
      REC20.lastAccepted = { lat: p[0], lon: p[1], ele: p[2], acc: p[3].acc || 0, time: Date.parse(p[3].time) };
      REC20.needSegment = false;
    }
    try { REC20.state = 'recording'; drain(); } finally { REC20.state = 'paused'; }
    if (REC20.lastFix) REC20.activeMs += Math.max(0, REC20.lastFix.time - (d.updatedAt || REC20.lastFix.time));
    REC20.needSegment = true;
    saveDraft20(true);
    updateRecordUi20();
    return REC20.accepted - prima;
  }
  $('recordResumeDraft20').onclick = () => {
    if (!REC20.draft) return;
    const nuovi = recupera();
    resumeRecording20();
    // Il GPS non si è mai fermato: si continua lo stesso pezzo.
    if (nuovi && Date.now() - REC20.lastFix.time < 180000) REC20.needSegment = false;
  };
  $('recordSaveDraft20').onclick = () => {
    if (!REC20.draft) return;
    recupera();
    saveRecording20(true);
    APP.gpsFerma();
  };
  // Scartando il recupero, o iniziando una registrazione nuova, il vecchio GPS si ferma.
  const togliBozza = clearDraft20;
  clearDraft20 = function () {
    const vecchia = REC20.draft && REC20.state === 'idle';
    togliBozza();
    if (vecchia) APP.gpsFerma();
  };
  function controllaServizio() {
    if (REC20.state !== 'idle') return;
    const d = REC20.draft;
    if (d) {
      if (d.state === 'recording' && JSON.parse(APP.gpsLeggi(String(Math.floor(d.lastFix ? d.lastFix.time : d.startedAt)))).length) {
        $('recordRecoveryText20').textContent += ' · Il telefono ha raccolto altri punti dopo la chiusura: Riprendi e Salva li tengono.';
      }
      return;
    }
    // Pagina chiusa prima del primo punto: non c'è bozza, ma il servizio può aver registrato.
    const lista = JSON.parse(APP.gpsLeggi('0'));
    if (lista.length < 2) { APP.gpsFerma(); return; }
    REC20.draft = { version: 20, state: 'recording', name: defaultRecordName20(), segments: [], waypoints: [], startedAt: lista[0].t, updatedAt: lista[0].t };
    showRecovery20();
    $('recordRecoveryText20').textContent = 'Registrazione iniziata ' + new Date(lista[0].t).toLocaleString('it-IT') + ' e continuata dal telefono. Riprendi e Salva tengono i suoi punti.';
    toast('Registrazione da recuperare trovata');
  }
  // Questa lettura arriva dopo quella della bozza già in corso.
  idbGet17('recordingDraft20').catch(() => {}).then(() => setTimeout(controllaServizio, 0));

  /* ---------- schermo acceso ---------- */
  applicaSchermo47 = async function (acceso) { APP.schermoAcceso(acceso); };

  /* ---------- testi e pulsanti che valgono solo per il sito ---------- */
  $('campo47').textContent = 'La registrazione è affidata a un servizio del telefono, che continua anche a schermo spento: lo vedi dalla notifica. Consenti la posizione precisa e nessuna restrizione della batteria. Se la pagina si chiude, riapri LolloTrek e scegli Riprendi o Salva. Pausa e ripresa creano pezzi separati nel GPX. I punti con GPS troppo impreciso o salti impossibili vengono filtrati.';
  ['installBtn2', 'downloadPwaZipBtn'].forEach(id => { if ($(id)) $(id).style.display = 'none'; });

  /* ---------- salvataggio dei file (GPX, backup, ZIP) ---------- */
  const blobs = new Map();
  const create = URL.createObjectURL.bind(URL);
  URL.createObjectURL = function (b) { const u = create(b); blobs.set(u, b); return u; };
  const toBase64 = blob => new Promise((res, rej) => {
    const r = new FileReader();
    r.onload = () => res(String(r.result).split(',')[1] || '');
    r.onerror = () => rej(r.error);
    r.readAsDataURL(blob);
  });
  let queue = Promise.resolve();
  async function saveFile(blob, name) {
    if (!APP.fileInizia(name)) { copiaFallita47(name); return; }
    let ok = true;
    try {
      for (let i = 0; i < blob.size && ok; i += 524288) ok = APP.fileAggiungi(await toBase64(blob.slice(i, i + 524288)));
    } catch (e) { ok = false; }
    APP.fileFine(ok);
    if (!ok) copiaFallita47(name);
  }
  const click = HTMLAnchorElement.prototype.click;
  HTMLAnchorElement.prototype.click = function () {
    const blob = this.download && blobs.get(this.href);
    if (!blob) return click.call(this);
    const name = this.download;
    queue = queue.then(() => saveFile(blob, name));
  };

  window.condividiFile66 = function (blob, name) {
    queue = queue.then(() => saveFile(blob, name)).then(() => APP.condividiUltimo());
  };

  /* ---------- tasto Indietro ---------- */
  const delSito = window.indietroAndroid;
  window.indietroAndroid = function () {
    if (delSito && delSito()) return true;
    const livelli = $('livelli45');
    if (livelli && livelli.classList.contains('on')) { livelli.classList.remove('on'); return true; }
    const piano = $('pianifica46');
    if (piano && piano.classList.contains('on')) { piano.classList.remove('on'); return true; }
    return indietro47();
  };
})();
