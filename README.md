# LolloGpx

Versione: **0.2.1**

by Lollo ®2026

PWA pubblicabile costruita dalla alpha.18 e dalle specifiche MD delle prove alpha.

## Novità 0.2.7

- **Menu → Catasto**: la mappa catastale sopra la carta (particelle, fabbricati, strade e acque), a sole linee (nere o rosse) o con i suoi colori, con trasparenza regolabile. Si vede da vicino e serve la rete.
- Fonte: servizio di consultazione WMS dell'Agenzia delle Entrate, titolare dei dati, licenza CC BY 4.0. Province di Trento e Bolzano escluse.
- La carta OpenTopoMap non diventa più grigia quando ti avvicini molto.

## Novità 0.2.6

- **Menu → Confini comunali**: scarichi il confine del comune al centro della mappa, o cercandolo per nome. Linea ben visibile o leggera, e se vuoi scurisce tutto quello che sta fuori. I comuni scaricati restano sul telefono. Dati © OpenStreetMap, indicativi.
- La mappa con la tua direzione in alto e la freccia per tornare all'auto ora tengono conto della declinazione magnetica.

## Novità 0.2.5

- **Menu → Bussola**: quadrante con l'azimut, scelta fra nord vero (carta) e magnetico, traguardo da bloccare o scrivere (con l'azimut inverso), declinazione e inclinazione magnetica del punto in cui sei. Funziona senza rete.
- Il calcolo usa il modello mondiale WMM2025 (NOAA), valido fino a novembre 2029, con il codice di [geomagnetism](https://github.com/naturalatlas/geomagnetism) © Natural Atlas, licenza Apache 2.0 (LICENZA-geomagnetism.txt).

## Novità 0.2.4

- **Bussola in alto a sinistra**, sotto «Carta», con l'ago rosso che indica il nord. Si vede anche mentre pianifichi (lì il nord resta sempre in alto).

## Novità 0.2.3

- **Pianifica: tre modalità**, ognuna col suo pulsante: **Assistita** (segue vie e sentieri), **Lineare** (punti uniti in linea diritta), **A mano** (disegni col dito). Quella in uso è arancione. Restano visibili anche con il riquadro ridotto.
- Le modalità si mescolano nello stesso percorso: ognuna vale per i pezzi che aggiungi mentre è accesa.
- In «A mano» anche «Torna al via» torna in linea diritta.
- Corretto: durante la pianificazione gli avvisi restavano nascosti dietro il riquadro; ora compaiono in alto.

## Novità 0.2.2

- **Pianifica: «prossimo tratto matita»**. Il pulsante gira fra «su vie», «matita» e «retta». Con la matita disegni il tratto col dito; con due dita sposti e ingrandisci la mappa; un tocco solo aggiunge un punto in linea diritta.
- **Gomma** nella pianificazione: passa il dito e cancella quel pezzo. Il buco lo ridisegni con la matita, oppure lo richiudi toccandolo (o dal fumetto della tappa vicina). Se salvi con un buco, il percorso resta diviso in più parti.
- Corretto: il tocco sulla linea del percorso per aggiungere una tappa non funzionava.
- Durante la pianificazione sono nascoste le scritte in basso (misure della traccia, strumento, coordinate), che si sovrapponevano al riquadro.

## Novità 0.2.1

- **Volantino e mappa** (Menu → Strumenti): volantino A4, immagine per WhatsApp e social, mappa per i partecipanti. Scelta della carta con le miniature, anteprima, poi immagine, PDF o Condividi. Serve la rete per le carte.
- Ci sono solo carte che permettono la copia citando la fonte (la fonte è scritta sul foglio). Le foto satellitari Esri sono escluse.

## Novità 0.2.0

- **Nuova disposizione**: in basso Mappa, Tracce, Pianifica, Menu e il tasto tondo per registrare; a destra SOS, bussola, posizione e zoom; in alto a sinistra «Carta» (scelta della carta e livelli).
- **Menu** con gli strumenti spiegati in una riga e il resto in gruppi che si aprono. Nessuna funzione tolta.
- **Scheda del posto**: tieni premuto sulla mappa (strumento Mano). Nome se è un punto di interesse caricato, quota (serve la rete), distanza e direzione da te, alba e tramonto, le tue tracce che passano lì, «Pianifica fin qui».

## Novità 0.1.7

- **Prima di partire** (APK): avvisa se la posizione è spenta, se è acceso il risparmio energetico, se il telefono può chiudere l'app o se l'ora automatica è spenta.
- **Segnale GPS perso**: bip dopo un minuto senza posizione (due minuti se non è mai arrivata); nell'APK anche notifica a schermo spento. Si spegne nel pannello Registra.
- **Controllo GPS** (APK, in Registra e nel Menu): satelliti visti e usati, forza del segnale, precisione e giudizio. Regole prese da LolloGPS.
- **Aggiorna dati A-GPS** (APK, serve la rete): chiede ad Android i dati di assistenza. Non cancella niente e non si sa quando il telefono ha finito.
- Corretto: nell'APK il tasto Indietro ora chiude anche SOS, legenda, pianificazione e le altre schermate.

## Novità 0.1.6

- **Sei in macchina?** Se la registrazione resta accesa e per un minuto si va troppo forte (oltre 14 km/h a piedi, 25 di corsa, 54 in MTB; spento con gli sci), l'app lo chiede: fermare e salvare fino a quel punto, togliere solo il tratto in auto, oppure continuare. Non cancella niente da sola. L'avviso suona (tre bip) e nell'APK arriva anche una notifica con suono a schermo spento; con il telefono in silenzioso non si sente. Si spegne nel pannello Registra. Può scattare anche su treno o funivia.

## Novità 0.1.5

- **Carte storiche**: aggiunta l'edizione IGM 1922-1934 (Città metropolitana di Torino, CC BY 4.0), tra quella del 1880-1882 e quella del 1955-1969. Stessi limiti: solo con la rete e solo in provincia di Torino.

## Novità 0.1.4

- **Carte storiche** nel pannello dei livelli: IGM 1880-1882 e IGM 1955-1969 (Città metropolitana di Torino, CC BY 4.0), con trasparenza regolabile, per ritrovare mulattiere e vecchi sentieri. Solo con la rete e solo in provincia di Torino. Non si scaricano per l'uso senza rete; il calcolo del percorso non le segue.

## Novità 0.1.3

- **Disegno assistito** (col dito o a due tocchi) ora calcola con **BRouter** come la pianificazione a punti, con la stessa scelta ⚡ Più corto / 🥾 Sentieri (si cambia in «Pianifica a punti»). Riserva: il servizio di prima.

## Novità 0.1.2

- **Pianifica a punti: percorso più corto.** Il servizio usato prima (routed-foot) poteva allungare molto (Sant'Ambrogio–Sacra di San Michele: 10 km invece di 2,8). Ora si usa **BRouter** (brouter.de), con la scelta **⚡ Più corto** / **🥾 Sentieri**; quote comprese. Se non risponde, si usa il servizio di prima e l'app lo dice. Per brouter.de non sono state trovate condizioni d'uso pubblicate né garanzie di disponibilità.
- Lo strumento di disegno assistito con il dito non è cambiato.

## Novità 0.1.1

- **Identificativo Android nuovo `it.lollo.lollotrek`**: l'app si installa accanto alla vecchia LolloGpx, con libreria propria (si riempie ripristinando la copia di sicurezza). Si riparte anche con una chiave di firma nuova, creata alla prima compilazione: **non serve** copiare quella vecchia, a differenza di quanto scritto per la 0.1.0.

## Novità 0.1.0

- **Nuovo repository `baudinolorenzo73/LolloTrek`** e numerazione che riparte. Il contenuto è quello della 4.0.57.
- L'identificativo Android non cambia; il numero interno (versionCode) continua a salire, così l'APK si installa sopra quello esistente **se firmato con la stessa chiave**: copiare `firma/debug.keystore` dal vecchio repository prima di pubblicare (vedi LEGGIMI.txt).

## Novità 4.0.0-alpha.57

- **Pianifica a punti** (Menu → Pianifica e modifica → Pianifica a punti): tocchi partenza, tappe e arrivo e il percorso segue i sentieri (routing.openstreetmap.de, profilo a piedi). Mostra distanza, salita e discesa stimate (quote del terreno Open-Meteo) e tempo. Si possono trascinare, togliere e inserire tappe, annullare, tornare al via, invertire, fare tratti in linea retta. Un punto di interesse diventa una tappa. Si salva in Libreria; la bozza non salvata resta.
- Per calcolare serve la rete. Il percorso calcolato può passare su strade o tracciati non adatti: va controllato sulla carta.

## Novità 4.0.0-alpha.56

- **L'app si chiama LolloTrek** (prima LolloGpx). Restano invariati l'identificativo Android, la memoria, il repository GitHub, il nome dell'APK (LolloGpx-x.y.z.apk) e le cartelle Download/LolloGpx e Pictures/LolloGpx: così si aggiorna sopra la versione installata e la libreria resta.
- **Punti di interesse** (Menu → 📍): acqua, rifugi e ripari, cime, parcheggi, ristoro, bus e treni, storia, soccorso. Da OpenStreetMap, per la zona inquadrata; restano sul telefono. Un punto si può aggiungere alla traccia, usare come parcheggio o aprire nel navigatore.

## Novità 4.0.0-alpha.55

- **Natura e geologia** (Menu → Configura la mappa): in Piemonte aree protette e Natura 2000, habitat, carta geologica, litologia, geositi e frane; in Valle d'Aosta carta geologica e dissesti. Con legenda e trasparenza. Solo con la rete.
- Habitat si vedono da vicino (zoom 14). In Valle d'Aosta aree protette e habitat non sono inclusi: il 29/12/2026 il servizio regionale dava errore. La carta geologica valdostana non ha legenda.
- La firma delle carte BDTRE passa a **CC BY 4.0**, come indicato dal geoportale della Regione Piemonte.

## Novità 4.0.0-alpha.54

- **Guida sulla traccia:** mentre segui una traccia vedi chilometri, salita e discesa che mancano, l'ora di arrivo (4 km/h, 300 m/h in salita, 500 m/h in discesa, senza soste) e il tramonto, con avviso se arriveresti tardi. Riconosce il verso opposto; il pulsante ⇄ lo cambia a mano. Funziona senza rete.
- **Parcheggio:** dal Menu salvi il punto dell'auto e al ritorno hai distanza e freccia in linea d'aria; «Apri nel navigatore» passa il punto alle mappe del telefono.
- Il tramonto è calcolato sull'orizzonte piatto: in valle fa buio prima.

## Novità 4.0.0-alpha.53

- **Emergenza** (in cima al Menu e nella barra mentre segui una traccia): coordinate grandi, gradi-primi-secondi, UTM, quota e precisione; chiamata al 112, SMS, condivisione e copia della posizione. Coordinate e quota si leggono anche senza rete.
- **Quota del GPS:** su Android ora è riportata al livello del mare (modello del geoide EGM2008, griglia di mezzo grado su Piemonte, Valle d'Aosta e Liguria). Prima risultava più alta di circa 40–55 m. Le tracce già salvate non cambiano. Si può spegnere in Impostazioni.

## Novità 4.0.0-alpha.52

- **Matita che si collega:** gli estremi aperti della traccia scelta hanno un cerchio verde. Se parti o arrivi lì vicino il tratto si aggancia (cerchio arancione) e diventa un pezzo solo: allunga un sentiero, chiude un vuoto, chiude un anello. Vale anche per la matita assistita.
- Un tocco solo non lascia più punti sparsi; il disegno resta scorrevole anche con molte tracce in libreria.
- **Gomma:** taglia esattamente sul bordo del cerchio, anche se muovi il dito in fretta; pulsanti − e + per la misura, che viene ricordata. Le passate a vuoto non riempiono Annulla.
- «Diretto» dopo la gomma chiude solo quel vuoto, non tutti i pezzi.

## Novità 4.0.0-alpha.51

- **Matita e gomma:** il cursore si vede appena scegli lo strumento, al centro della mappa, e resta dove hai toccato l'ultima volta.
- **Reticolo delle coordinate** nel pannello dei livelli: nascosto, gradi oppure UTM (chilometrico, datum WGS84).

## Novità 4.0.0-alpha.50

- **Cancella** nel riquadro che si apre toccando una traccia. Chiede conferma e sposta la traccia nel Cestino: si recupera con Annulla o dalla Libreria. Le tracce bloccate non si cancellano.

## Novità 4.0.0-alpha.49

- **Firma dell'APK corretta.** Fino alla 4.0.48 GitHub ignorava la chiave di `firma/` e ne creava una nuova a ogni compilazione: per questo l'APK non si installava sopra il precedente. Ora la chiave è indicata in `app/build.gradle` e il workflow si ferma se la firma non corrisponde.
- Per passare alla 4.0.49 da un APK precedente va disinstallata l'app una volta, dopo il Backup JSON completo.
- L'app è identica alla 4.0.48.

## Novità 4.0.0-alpha.48

- **Icona nuova**: curve di livello con la traccia che arriva in cima, per il sito e per l'APK (icona adattiva Android).
- **Logo «Oltre il sentiero con Lollo»** nella testata del Menu e in Impostazioni, accanto alla versione. Si vede anche senza rete.
- Nessun dato cambia formato: libreria e backup precedenti restano validi.

## Novità 4.0.0-alpha.47

- **Recupero della registrazione (APK)**: «Riprendi» e «Salva» tengono anche i punti raccolti dal telefono dopo la chiusura della pagina; «Salva» e «Scarta» fermano il GPS. Si recupera anche se la pagina si chiude prima del primo punto.
- **Registrazioni lunghe (APK)**: il file delle posizioni non viene più riletto da capo ogni secondo.
- **Segui la traccia**: se sei lontano lo dice subito; lo schermo resta acceso (si può spegnere la scelta).
- **Registrazione**: «Avvia» è in alto, subito sotto lo stato.
- **Copia di sicurezza**: data dell'ultima copia in Impostazioni e promemoria nel Menu dopo 14 giorni, solo se ci sono tracce nuove o modificate.
- **Ricerca senza carta**: pulsante per caricarla subito.
- Pulsanti dei menu alti almeno 44 punti. Indietro torna al Menu, se la pagina è stata aperta da lì. «Deleted» si chiama «Cestino».
- Nessun dato cambia formato: libreria e backup precedenti restano validi.

## Novità 4.0.0-alpha.46

- **Menu raggruppato** in un elenco compatto: Registrazione, Segui la traccia, Ricerca, Meteo · Le mie tracce, I miei luoghi, Pianifica e modifica · Configura la mappa, Mappe e risorse · Configura lo schermo, Impostazioni. La pagina «Altro» non c'è più: i suoi comandi sono nelle pagine giuste.
- **Pianifica un percorso**: crea un percorso nuovo, modifica quello scelto, apri, importa, ultime modificate.
- **Configura lo schermo**: scegli quali pulsanti e dati vedere sulla mappa. La scelta entra nel backup, non negli assetti.
- «Livelli» si chiama **Configura la mappa** e contiene anche combinazioni pronte, ordine e opacità dei livelli.
- **Ricerca** riunisce luoghi della carta, sentieri della Valle d'Aosta, OpenStreetMap, RPE e Wikiloc.
- Nessun dato cambia formato: libreria e backup precedenti restano validi.

## Novità 4.0.0-alpha.45

- Pulsante **Livelli** sulla mappa: mappa di fondo, isoipse, sentieri, rilievo, carta dal telefono e tracce in un solo riquadro.
- **Isoipse Piemonte** sopra qualsiasi mappa (WMS regionale `wms_sfondo_cart_rif`, livello `CurvaLivello`): ogni 50 m a zoom 15, ogni 10 m da zoom 16, tre intensità. Solo Piemonte.
- Le isoipse accese si scaricano insieme alla zona senza rete, oppure da sole.
- Carta dal telefono: interruttori separati per isoipse, sentieri RPE, altri sentieri, acqua, rifugi, cime e parcheggi; opacità regolabile.
- **I miei assetti**: salva la vista e richiamala con un tocco. Sono inclusi nel backup.

## Novità 4.0.0-alpha.44

- Foto lungo il percorso: pulsante 📷 sulla mappa (scatta o dalla galleria). Tocca l’icona sulla mappa per vederla.
- Salvando il GPX di un percorso con foto si ottiene anche «…-foto.zip». Le foto sono incluse nel backup.

## Novità 4.0.0-alpha.43

- Bussola in «DIR»: puoi ingrandire e spostare la mappa senza tornare a nord. «Torna su di me» ti ricentra.
- Un tocco salva due GPX: «…-con-dati» e «…-pulito» (si può spegnere in Le mie tracce).

## Novità 4.0.0-alpha.42

- Carta dal telefono: scritta delle fonti più corta sulla mappa (quella completa resta nell’elenco delle carte).

## Novità 4.0.0-alpha.41

- **Le mie tracce**: pulsante **Cerca doppioni (tracce simili)**.

## Novità 4.0.0-alpha.40

- APK: all’avvio (con rete) controlla le Releases di GitHub e propone di scaricare la versione nuova. Nel menu: **Controlla aggiornamenti app**. L’installazione va sempre confermata a mano.

## Novità 4.0.0-alpha.39

- Carta dal telefono: punti utili (acqua, rifugi, cime, parcheggi) e **Trova nella carta** (nomi e punti più vicini).

## Novità 4.0.0-alpha.38

- Modifica traccia → **📋 Scheda di rilievo**: dati del percorso, tempi stimati, punti notevoli con foto; crea uno ZIP (scheda, GPX, foto) da consegnare all'ente. La scheda non entra nel backup.

## Novità 4.0.0-alpha.37

- Carta dal telefono: percorsi escursionistici RPE con il numero del sentiero (dallo zoom 14).

## Novità 4.0.0-alpha.36

- Carta dal telefono: mostra la **fonte** dei dati sulla mappa e nell'elenco.

## Novità 4.0.0-alpha.35

- Configura mappa → **Carta dal telefono**: carica un file `.lollocarta` (carta dettagliata), funziona senza rete. La carta non è inclusa nell'app e non entra nel backup.

## Novità 4.0.0-alpha.34

- **Normalizza** corretto (sulle tracce fitte cancellava quasi tutti i punti).
- **Semplifica** con forza a scelta (predefinita 2 m), che rispetta anche la quota.
- **Gomma**: cerchio visibile; cancella anche la linea tra due punti lontani.

## Novità 4.0.0-alpha.33

- **🚩 Parti da qui**: toccando un anello, il punto toccato diventa partenza e arrivo (si annulla con Annulla).

## Novità 4.0.0-alpha.32

- Modifica traccia → **Correggi le quote dal terreno** (modello Copernicus via Open-Meteo, passo circa 90 m). Si annulla con Annulla.

## Novità 4.0.0-alpha.31

- Nuova carta **Piemonte 1:10.000 in bianco e nero** (BDTRE 2026), scaricabile per l’uso senza rete.

## Novità 4.0.0-alpha.30

- Distanza e dislivello ignorano il rumore del GPS (spostamenti sotto 4 m, quota sotto 5 m); con gli orari c’è il **tempo in movimento**.
- **Segui la traccia**: avviso con suono e vibrazione se esci dal percorso (30–200 m). A schermo spento non è garantito.
- **Meteo** a 4 giorni (Open-Meteo, CC BY 4.0) sul punto più alto della traccia. Vengono inviate solo le coordinate arrotondate di quel punto.
- **Mappe senza rete**: zone scaricabili dalla carta 1:25.000 del Piemonte (Geoportale, CC BY 2.5 IT) e dalla CTR della Valle d’Aosta (SCT). Solo servizi pubblici regionali.

## Novità 4.0.0-alpha.29

- In basso: REC, Libreria e **Menu**. Il Menu è un elenco: Configura mappa, Le mie tracce, Cerca sentieri, Modifica traccia, Configurazione, Altro.
- **Configurazione**: registrazione, velocità di cammino, backup, app; le voci avanzate sono chiuse.
- **Percorsi pianificati (linee tratteggiate)**: se un file GPX ha anche la traccia registrata restano nascosti (interruttore in Configura mappa). Nessun dato viene cancellato.

## alpha.28: un solo progetto per PWA e APK

- Lo stesso ZIP pubblica il sito e compila l'app Android (APK nelle Releases del repository). Istruzioni in [LEGGIMI.txt](LEGGIMI.txt).
- Le pagine stanno solo nella radice: `app/build.gradle` le copia nell'APK e aggiunge `android.js`, l'unica parte specifica di Android.
- L'APK registra il GPS con un servizio in primo piano, anche a schermo spento (Android 10 o superiore).

## alpha.27: registrazione meno ingombrante

- Il riquadro di registrazione è alto circa la metà: distanza, velocità, quota e GPS su una riga, quattro tasti bassi sotto. Il tempo si legge sul pulsante **REC**.
- **Bussola:** un tocco mette in alto la tua direzione (GPS in movimento, sensore del telefono da fermo), un altro tocco o un trascinamento tornano a nord. Con la mappa ruotata non si disegna né si tocca la traccia.
- **Limite:** con lo schermo spento o con un’altra app davanti, Android sospende le app web e la registrazione può avere buchi.

## alpha.26: sentieri della Valle d’Aosta

- In **Strumenti → Online** si cercano 1.100 itinerari del catasto regionale, per nome, località, segnavia o **Qui in mappa**. Funziona anche senza rete.
- **Anteprima** mostra il sentiero; **Importa** lo mette in Libreria (una sola volta).
- I sentieri non hanno quote, quindi D+ e D- restano a zero.
- Dati del 17 novembre 2026, ripresi da LolloGpx 2.5.0. Fonte: Struttura Forestazione e Sentieristica della Regione Autonoma Valle d’Aosta, [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/deed.it). La fonte resta anche nei GPX esportati.

## alpha.25: PWA più sicura

- Se esce una versione nuova mentre l’app è aperta compare **⬆ Aggiorna alla …**. Durante una registrazione chiede prima di salvarla.
- **Pulisci cache app** riscarica i file invece di cancellarli: senza rete non tocca niente.
- Icona tonda di Android: la “L” non viene più tagliata.

## alpha.24: tracce visibili e più veloce

- Tracce più spesse, con bordo bianco (nero quella selezionata) e colori più vivaci. I colori salvati non cambiano.
- Toccando una traccia con lo strumento **Mano** si apre una scheda con Scheda, Modifica e GPX. Sul telefono succede anche toccandola in Libreria.
- Ricerca, ridisegno della mappa e Annulla più leggeri con tante tracce.
- Molti sentieri KML/GeoJSON importati insieme valgono un solo passo di Annulla.

## alpha.23: dati più al sicuro

- L’app chiede al telefono di non cancellare i dati quando lo spazio scarseggia. L’esito si vede nella scheda **PWA**.
- Se il salvataggio della libreria fallisce compare un avviso.
- Una modifica isolata viene scritta subito, e quando l’app va in secondo piano si scrive anche ciò che è in attesa.
- Dopo lo Stop, la bozza della registrazione si cancella solo quando la traccia è salvata.

## alpha.22: telefono compatto

- Sugli schermi piccoli pulsanti, barra strumenti e riquadri sono più piccoli e non si sovrappongono.
- I tasti Mappa, Pro e Gemelle in alto a destra non ci sono più: si aprono da **Strumenti**, schede Mappe, Pro e Gemelle.
- Sul telefono le schede del pannello vanno a capo e si vedono tutte.
- Stessi colori e stesse funzioni.

## Correzioni alpha.21

- **A-B:** un tocco sulla linea sceglie un solo punto.
- **Lucchetto:** la traccia bloccata non si può più tagliare, invertire, chiudere ad anello, ridisegnare o spostare.
- **Privacy:** il taglio vale anche per l’export della registrazione. Nel CSV la partenza risulta `nascosta`.
- **Attività automatica:** riconosce solo parole intere. Le attività già salvate non cambiano: si correggono con **Dati**.
- **Contatore Libreria** senza le tracce in Deleted. **Nomi file** con accenti e altri alfabeti.
- **Offline:** Leaflet 1.9.4 e JSZip 3.10.1 sono dentro l’app (cartella `vendor/`). Le mappe restano online.
- **Cache:** vengono cancellate solo quelle di LolloGpx, non quelle delle altre app dello stesso sito.
- **Libreria:** se IndexedDB non si legge all’avvio, non viene sovrascritta e compare un avviso.
- **Backup:** data e ora nel nome, include WMS personalizzato e impostazioni di registrazione. Il ripristino si può annullare; unendo restano anche le raccolte.
- **Registrazione:** Stop non resta più bloccato con soli punti isolati; il recupero usa la bozza più recente.

La grafica non cambia. Non ancora fatto: velocità con librerie grandi (migliorata in alpha.24).

## Novità alpha.20c: scelta tracce e azioni in blocco

- **Libreria:** spunta singole tracce oppure usa **Spunta filtrate**, **Spunta tutte**, **Inverti filtrate**, **Nessuna spunta**. Poi scegli azione e ambito: **tracce spuntate**, **tracce nei filtri** o **tutte le tracce in libreria**.
- Azioni Libreria: mostra/nascondi, preferite, blocca/sblocca, Deleted, ripristina, duplica, ZIP GPX, aggiungi/togli collezione.
- **Gemelle:** ogni coppia ha **Scegli**. Puoi scegliere visibili, solo 100%, tutte o nessuna, poi applicare l’azione alle **selezionate** o a **tutte** sopra una somiglianza minima scelta da te.
- Azioni Gemelle in blocco: Seconda in Deleted, Conserva varianti, Unisci in copia, Mostra sulla mappa. Per Deleted tengo sempre una traccia per gruppo collegato e salto le bloccate.
- Conferma con conteggi prima delle azioni importanti e cronologia Annulla alleggerita per librerie grandi.

## Correzione alpha.20b: Gemelle con librerie grandi

- Corregge il blocco pagina in **Gemelle** con centinaia di tracce: prima ogni coppia ricalcolava statistiche e forma di entrambe le tracce.
- Ora statistiche e forma vengono preparate una sola volta per traccia, le coppie impossibili vengono scartate prima del confronto forma e l’analisi procede a blocchi con avanzamento e annullamento.
- Risultati mostrati 50 alla volta. **Seconda in Deleted** non rifà più tutta l’analisi.
- Cache statistiche durante ogni render e rendering differito delle card fuori schermo in Libreria/Gemelle.

## Novità alpha.20: registrazione GPX

- Pulsante **REC** sempre visibile e scheda **Registra**.
- Avvio, pausa, ripresa, Stop e salva, scarta e segna punto/waypoint durante la registrazione.
- Linea rossa in tempo reale, posizione GPS con cerchio di precisione, segui mappa disattivabile spostando la mappa.
- Tempo, distanza, velocità, quota, D+/D−, precisione GPS, punti salvati e punti filtrati.
- Profili punti Escursione 5 m, Preciso 2 m e Risparmio 10 m; limite precisione GPS ±25/50/100 m o nessun limite.
- Filtro punti troppo vicini, GPS impreciso, salti impossibili e ripresa dopo sospensione: pausa o salto lungo creano un nuovo segmento GPX, senza linea inventata.
- Bozza automatica in localStorage e IndexedDB: se l’app si chiude, al ritorno propone Riprendi, Salva in libreria o Scarta.
- Salvataggio diretto in libreria con attività, nome, tempi, quote, waypoint e GPX originale completo; export GPX completo immediato o automatico allo Stop.
- Schermo acceso opzionale con Wake Lock quando supportato. Limite PWA: se Android sospende l’app a schermo bloccato o in background, il GPS può fermarsi; al ritorno la registrazione riparte con un nuovo pezzo.

## Correzione alpha.19b

- Corregge lo ZIP alpha.19 precedente: reinserisce il pannello HTML **Sorgenti regionali verificate** e **Sentieri importabili** in Mappe.
- Nessuna funzione rimossa rispetto alla alpha.19 progettata.

## Novità alpha.19

- Sorgenti regionali verificate con stato reale: attiva, ufficiale esterna, importabile, catalogo da collegare.
- Valle d’Aosta Ortofoto 2024 WMS attiva come base o livello Sopra, layer Ortofoto_2024.
- Sentieri Valle d’Aosta: collegamento geoSentieri ufficiale ed import GPX/GeoJSON/KML.
- RPE Piemonte: pagina ufficiale validati/non validati, ricerca e import relazioni RPE da OpenStreetMap via Overpass, import per ID/link relazione.
- Piemonte BDTRE e Ortofoto AGEA catalogati onestamente; WMS personalizzato salvato per usare endpoint e layer copiati dal Geoportale.
- Import file sentieri GeoJSON e KML oltre a GPX/ZIP.

## Novità alpha.18

- Due dita con gomma, matita, lazo e assistita: secondo dito annulla il tratto in corso e passa a spostamento/pinch zoom mappa; sollevando un dito lo strumento non riparte.
- Collezioni manuali, raccolte dinamiche da filtri salvati, filtri completi attività/anno/km/D+ e mappa che segue i filtri.
- Export ZIP in cartelle per vallata/collezione/anno/attività, GPX multitrack, CSV libreria e privacy export con raggio partenza/arrivo e zone privacy.

- Dati sicuri: libreria in IndexedDB, migrazione dal salvataggio locale, backup e restore JSON completo con Deleted.
- Import GPX conservativo: file originale, TRK e RTE separati, waypoint, tempi, estensioni e metadata.
- Export a scelta: pulito, completo ricostruito oppure originale se la traccia non è modificata.
- Libreria: Deleted con ripristino, preferite, lucchetto, colore, ordinamento e filtri.
- Livelli mappa a quattro piani: base, rilievo, sopra, traccia sempre sopra; occhi, opacità separate, preset composizione, Moltiplica, intensità e avviso doppia ombreggiatura.
- Lazo libero ad anello, con tratti attraversati inclusi, elimina, semplifica solo lazo, estrai copia, inverti e sposta gruppo.
- Editor: gomma regolabile, barra del vuoto, assistita segui disegno distinta da percorso breve, ridisegna A-B, unione pezzi orientata, unisci due tracce in copia, dividi in A, cursori A-B, marcatori km, cronologia cliccabile e originale recuperabile.
- Quote nuovi pezzi interpolate dagli ancoraggi, niente quota zero automatica quando manca il dato.
- Pro a sotto-schede: Diagnostica con punteggio e riparazioni in anteprima, Waypoint POI, Segmenti reinseribili, Tappe Tempi Naismith/Munter/Tobler, Scheda CAI Sicurezza ricaricata, Misura Coordinate e Statistiche.
- Gemelle con confronto forma e azioni manuali: mostra entrambe, conserva varianti, unisci in copia, seconda in Deleted. Mai cancellazione automatica.
- Menu principale pulito come alpha.16: Mappa, Pro, Gemelle. PWA e Scarica ZIP restano nel pannello PWA.

Sito: https://baudinolorenzo73.github.io/LolloGpx/

## Pubblicazione

Pubblicare questo ZIP con Pubblica sul repository `baudinolorenzo73/LolloGpx`, controllando l’anteprima prima di confermare.

## Test consigliati

- Importare GPX Wikiloc Originale con waypoint e controllare export completo/originale.
- Importare GPX con RTE e TRK insieme.
- Cancellare con gomma e provare Libero, Assistita, Diretto, Lascia aperto.
- Disegnare lazo libero su un groviglio e semplificare solo il lazo.
- Mandare una traccia in Deleted e ripristinarla.
- Fare backup JSON, chiudere e riaprire PWA installata.
- Con gomma, matita e lazo: iniziare con un dito, aggiungere il secondo e verificare annullamento tratto + pinch zoom.
- Creare una collezione, salvare una raccolta da filtri ed esportare ZIP in cartelle.

- In Mappe: usare VdA Ortofoto 2024 come base/sopra, cercare RPE vicino al centro mappa e importare una relazione, aprire geoSentieri VdA.
