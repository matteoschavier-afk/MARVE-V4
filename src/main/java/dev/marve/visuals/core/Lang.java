package dev.marve.visuals.core;

import java.util.HashMap;
import java.util.Map;

/** Uebersetzungen. Zeile: Schluessel|Deutsch|English|Español|Italiano (leer = wie Schluessel). */
public final class Lang {
   private static final Map<String, String[]> TABLE = new HashMap<>();

   private Lang() {
   }

   public static String tr(String s, int lang) {
      String[] row = TABLE.get(s);
      return row == null || row[lang].isEmpty() ? s : row[lang];
   }

   private static void load(String block) {
      for (String line : block.split("\n")) {
         String[] p = line.split("\\|", -1);
         if (p.length == 5) {
            TABLE.put(p[0], new String[]{p[1], p[2], p[3], p[4]});
         }
      }
   }

   static {
      // Menue
      load("""
Search|Suche||Buscar|Cerca
All modules|Alle Module||Todos los módulos|Tutti i moduli
Settings|Einstellungen||Ajustes|Impostazioni
Visual client|Visual-Client||Cliente visual|Client visivo
Search modules...|Module suchen...||Buscar módulos...|Cerca moduli...
No settings|Keine Einstellungen||Sin ajustes|Nessuna impostazione
Nothing found|Nichts gefunden||Nada encontrado|Nessun risultato
Right-click a card for settings|Rechtsklick auf eine Karte für Einstellungen||Clic derecho en una tarjeta para ajustes|Clic destro su una scheda per le opzioni
Modules|Module||Módulos|Moduli
Click to open|Klick zum Öffnen||Clic para abrir|Clicca per aprire
Scroll or arrow keys to turn  ·  Type to search|Mausrad / Pfeiltasten drehen  ·  Tippen sucht||Rueda o flechas para girar  ·  Escribe para buscar|Rotella o frecce per girare  ·  Scrivi per cercare
Drag elements, press Esc to save|Elemente ziehen, Esc speichert||Arrastra los elementos, Esc guarda|Trascina gli elementi, Esc salva
Preset saved|Preset gespeichert||Preset guardado|Preset salvato
Invalid name|Ungültiger Name||Nombre no válido|Nome non valido
Preset loaded|Preset geladen||Preset cargado|Preset caricato
Preset not found|Preset nicht gefunden||Preset no encontrado|Preset non trovato
Client ID saved. Now:|Client-ID gespeichert. Jetzt:||ID de cliente guardado. Ahora:|ID client salvato. Ora:
Emote not found|Emote nicht gefunden||Emote no encontrado|Emote non trovata
Unknown command|Unbekannter Befehl||Comando desconocido|Comando sconosciuto
Sky|Himmel||Cielo|Cielo
Himmel & Aurora||Sky & aurora|Cielo y aurora|Cielo e aurora
Hit Particles|Trefferpartikel||Partículas de golpe|Particelle di colpo
Treffer & Kills||Hits & kills|Golpes y bajas|Colpi e uccisioni
Cosmetics|Kosmetik||Cosméticos|Cosmetici
Hut, Flügel, Trails||Hats, wings, trails|Gorros, alas, estelas|Cappelli, ali, scie
World|Welt||Mundo|Mondo
Atmosphäre||Atmosphere|Atmósfera|Atmosfera
HUD|||Interfaz|Interfaccia
Anzeigen||Displays|Indicadores|Indicatori
Client||||
Theme & Presets|Design & Presets||Tema y presets|Tema e preset
""");
      // Module
      load("""
Snowfall|Schneefall||Nevada|Nevicata
Sky Gradient|Himmelsverlauf||Degradado del cielo|Sfumatura del cielo
Rainbow Arc|Regenbogen||Arcoíris|Arcobaleno
Galaxy Spiral|Galaxiespirale||Espiral galáctica|Spirale galattica
Crystals|Kristalle||Cristales|Cristalli
Light Pillars|Lichtsäulen||Pilares de luz|Colonne di luce
Butterflies|Schmetterlinge||Mariposas|Farfalle
Jellyfish|Quallen||Medusas|Meduse
Portal Rings|Portalringe||Anillos portal|Anelli portale
Planets|Planeten||Planetas|Pianeti
Comets|Kometen||Cometas|Comete
Fireworks|Feuerwerk||Fuegos artificiales|Fuochi d'artificio
Meteor Rain|Meteorregen||Lluvia de meteoros|Pioggia di meteore
Nebula Clouds|Nebelwolken||Nubes nebulosas|Nubi nebulose
Star Orbit|Sternenbahn||Órbita estelar|Orbita stellare
Fireflies|Glühwürmchen||Luciérnagas|Lucciole
Bubbles|Blasen||Burbujas|Bolle
Leaves|Blätter||Hojas|Foglie
Embers|Funken||Brasas|Braci
Confetti|Konfetti||Confeti|Coriandoli
Flame Aura|Flammenaura||Aura de fuego|Aura di fuoco
Heart Aura|Herzaura||Aura de corazones|Aura di cuori
Atom Rings|Atomringe||Anillos atómicos|Anelli atomici
Helix|||Hélice|Elica
Frost Aura|Frostaura||Aura de hielo|Aura di gelo
Lightning|Blitz||Rayo|Fulmine
Shockwave|Schockwelle||Onda expansiva|Onda d'urto
Love Hit|Herztreffer||Golpe de amor|Colpo d'amore
Firework Hit|Feuerwerkstreffer||Golpe de fuegos|Colpo pirotecnico
Slash|Schwerthieb||Tajo|Fendente
Wave Banner|Wellenbanner||Cartel ondulado|Striscione ondulato
Equalizer|||Ecualizador|Equalizzatore
Radar||||
Heartbeat|Herzschlag||Latido|Battito
Loader|Ladebalken||Barra de carga|Barra di caricamento
Menu Sparkles|Menü-Funkeln||Destellos del menú|Scintille nel menu
Menu Bubbles|Menü-Blasen||Burbujas del menú|Bolle nel menu
Menu Meteors|Menü-Meteore||Meteoros del menú|Meteore nel menu
Menu Waves|Menü-Wellen||Olas del menú|Onde nel menu
Cursor Trail|Mausspur||Estela del cursor|Scia del cursore
Hats|Hüte||Gorros|Cappelli
Emotes|||Gestos|Emote
Key Effects|Tasteneffekte||Efectos por tecla|Effetti da tasto
Fairies|Feen||Hadas|Fate
Spark Aura|Funkelaura||Aura brillante|Aura scintillante
Magic Circle|Zauberkreis||Círculo mágico|Cerchio magico
Ribbons|Bänder||Cintas|Nastri
Butterfly Aura|Schmetterlingsaura||Aura de mariposas|Aura di farfalle
Snow Aura|Schneeaura||Aura de nieve|Aura di neve
Orb Aura|Kugelaura||Aura de orbes|Aura di sfere
Comic Words|Comic-Wörter||Palabras de cómic|Parole da fumetto
Cross Cut|Kreuzhieb||Corte en cruz|Taglio a croce
Vortex|Wirbel||Vórtice|Vortice
Ice Spikes|Eisstacheln||Púas de hielo|Spuntoni di ghiaccio
Energy Sphere|Energiekugel||Esfera de energía|Sfera di energia
Wings|Flügel||Alas|Ali
Orbit Orbs|Kreisende Kugeln||Orbes en órbita|Sfere orbitanti
Shooting Stars|Sternschnuppen||Estrellas fugaces|Stelle cadenti
Watermark|Wasserzeichen||Marca de agua|Filigrana
Coordinates|Koordinaten||Coordenadas|Coordinate
Clock|Uhr||Reloj|Orologio
Combo Counter|Combo-Zähler||Contador de combos|Contatore combo
Lyrics|Songtexte||Letras|Testi
Hit Effects|Treffereffekte||Efectos de golpe|Effetti colpo
China Hat|Kegelhut||Sombrero cónico|Cappello a cono
Trails|Spuren||Estelas|Scie
Shield|Schild||Escudo|Scudo
Constellation|Sternbild||Constelación|Costellazione
Aurora|Polarlicht||Aurora|Aurora
Petals|Blütenblätter||Pétalos|Petali
Lanterns|Laternen||Farolillos|Lanterne
Stardust|Sternenstaub||Polvo estelar|Polvere di stelle
Grid|Bodengitter||Cuadrícula|Griglia
Energy|Energie||Energía|Energia
Block Overlay|Block-Markierung||Resaltado de bloque|Evidenzia blocco
Kill Effects|Kill-Effekte||Efectos de baja|Effetti uccisione
Footsteps|Fußspuren||Huellas|Impronte
Jump Circles|Sprungringe||Círculos de salto|Cerchi di salto
Halo|Heiligenschein||Aureola|Aureola
Target Ring|Zielring||Anillo de objetivo|Anello bersaglio
Ambience|Ambiente||Ambiente|Ambiente
FPS Counter|FPS-Anzeige||Contador FPS|Contatore FPS
CPS Counter|CPS-Anzeige||Contador CPS|Contatore CPS
Keystrokes|Tastenanzeige||Teclas pulsadas|Tasti premuti
Crosshair|Fadenkreuz||Mira|Mirino
Theme|Design||Tema|Tema
Presets|||Preajustes|Preset
""");
      // Kurzbeschreibungen
      load("""
Atmosphere|Atmosphäre||Atmósfera|Atmosfera
Multicolor sky|Bunter Himmel||Cielo multicolor|Cielo multicolore
Huge rainbow|Riesiger Regenbogen||Arcoíris gigante|Arcobaleno gigante
Spinning galaxy|Drehende Galaxie||Galaxia giratoria|Galassia rotante
Floating crystals|Schwebende Kristalle||Cristales flotantes|Cristalli fluttuanti
Beams of light|Lichtstrahlen||Rayos de luz|Fasci di luce
Fluttering wings|Flatternde Flügel||Alas revoloteando|Ali svolazzanti
Drifting glow|Treibendes Leuchten||Brillo a la deriva|Bagliore alla deriva
Spinning portals|Drehende Portale||Portales giratorios|Portali rotanti
Planets with rings|Planeten mit Ringen||Planetas con anillos|Pianeti con anelli
Bright comets|Helle Kometen||Cometas brillantes|Comete luminose
Sky fireworks|Feuerwerk am Himmel||Fuegos en el cielo|Fuochi nel cielo
Falling meteors|Fallende Meteore||Meteoros cayendo|Meteore cadenti
Glowing clouds|Leuchtende Wolken||Nubes luminosas|Nuvole luminose
Moving stars|Wandernde Sterne||Estrellas móviles|Stelle in movimento
Glowing bugs|Leuchtkäfer||Bichos luminosos|Insetti luminosi
Rising bubbles|Steigende Blasen||Burbujas ascendentes|Bolle che salgono
Autumn leaves|Herbstlaub||Hojas de otoño|Foglie d'autunno
Rising sparks|Steigende Funken||Chispas ascendentes|Scintille che salgono
Party rain|Partyregen||Lluvia de fiesta|Pioggia di festa
Fire around you|Feuer um dich||Fuego a tu alrededor|Fuoco intorno a te
Floating hearts|Schwebende Herzen||Corazones flotantes|Cuori fluttuanti
Orbiting atoms|Kreisende Atome||Átomos en órbita|Atomi in orbita
Double spiral|Doppelspirale||Doble espiral|Doppia spirale
Icy sparkle|Eisiges Funkeln||Destello helado|Scintillio gelido
Lightning strike|Blitzeinschlag||Caída de rayo|Colpo di fulmine
Ground wave|Bodenwelle||Onda en el suelo|Onda a terra
Heart burst|Herzexplosion||Estallido de corazones|Esplosione di cuori
Colour burst|Farbexplosion||Estallido de color|Esplosione di colore
Sword slash|Schwerthieb||Golpe de espada|Colpo di spada
Overlay|Anzeige||Superposición|Sovrimpressione
Twinkling menu|Funkelndes Menü||Menú centelleante|Menu scintillante
Menu bubbles|Blasen im Menü||Burbujas en el menú|Bolle nel menu
Menu meteors|Meteore im Menü||Meteoros en el menú|Meteore nel menu
Bottom waves|Wellen unten||Olas abajo|Onde in basso
Mouse trail|Mausspur||Rastro del ratón|Scia del mouse
14 hats|14 Hüte||14 gorros|14 cappelli
Press B|Taste B||Pulsa B|Premi B
Press V or N|Taste V oder N||Pulsa V o N|Premi V o N
Fairies around you|Feen um dich||Hadas a tu alrededor|Fate intorno a te
Glitter around you|Glitzer um dich||Purpurina a tu alrededor|Glitter intorno a te
Runes at your feet|Runen zu deinen Füßen||Runas a tus pies|Rune ai tuoi piedi
Flowing ribbons|Fließende Bänder||Cintas fluidas|Nastri fluenti
Butterflies around you|Schmetterlinge um dich||Mariposas a tu alrededor|Farfalle intorno a te
Snow circles you|Schnee umkreist dich||La nieve te rodea|La neve ti circonda
Glowing orbs|Leuchtkugeln||Orbes brillantes|Sfere luminose
POW and BAM|PENG und BUMM||PUM y ZAS|BUM e SBAM
Double slash|Doppelhieb||Doble tajo|Doppio fendente
Spinning swirl|Drehender Wirbel||Remolino giratorio|Turbine rotante
Frozen burst|Eisexplosion||Estallido helado|Esplosione di ghiaccio
Expanding bubble|Wachsende Blase||Burbuja en expansión|Bolla in espansione
Effects|Effekte||Efectos|Effetti
Appearance|Aussehen||Apariencia|Aspetto
Config|Konfiguration||Configuración|Configurazione
Sky presets|Himmel-Vorlagen||Cielos predefiniti|Cieli predefiniti
3D Spotify lyrics|3D-Spotify-Songtexte||Letras 3D de Spotify|Testi 3D di Spotify
Hit particles|Trefferpartikel||Partículas de golpe|Particelle di colpo
Animated hat|Animierter Hut||Gorro animado|Cappello animato
Glowing trail|Leuchtspur||Estela brillante|Scia luminosa
Frame rate|Bildrate||Fotogramas por segundo|Fotogrammi al secondo
Clicks per second|Klicks pro Sekunde||Clics por segundo|Clic al secondo
Key display|Tastenanzeige||Vista de teclas|Vista tasti
Custom crosshair|Eigenes Fadenkreuz||Mira personalizada|Mirino personalizzato
Colors & style|Farben & Stil||Colores y estilo|Colori e stile
Save & load|Speichern & laden||Guardar y cargar|Salva e carica
Jump rings|Sprungringe||Anillos al saltar|Anelli di salto
Ring of light|Lichtring||Anillo de luz|Anello di luce
Target marker|Zielmarkierung||Marcador de objetivo|Indicatore bersaglio
Floating particles|Schwebende Partikel||Partículas flotantes|Particelle fluttuanti
Energy bubble|Energieblase||Burbuja de energía|Bolla di energia
Linked stars|Verbundene Sterne||Estrellas unidas|Stelle collegate
Sky curtains|Himmelsschleier||Cortinas en el cielo|Tende nel cielo
Falling petals|Fallende Blüten||Pétalos que caen|Petali che cadono
Sky lanterns|Himmelslaternen||Farolillos voladores|Lanterne volanti
Twinkling stars|Funkelnde Sterne||Estrellas titilantes|Stelle scintillanti
Glowing wings|Leuchtflügel||Alas brillantes|Ali luminose
Circling lights|Kreisende Lichter||Luces giratorias|Luci rotanti
Night streaks|Nachtstreifen||Destellos nocturnos|Scie notturne
Logo||||Logo
Local time|Ortszeit||Hora local|Ora locale
Your position|Deine Position||Tu posición|La tua posizione
Hit streak|Trefferserie||Racha de golpes|Serie di colpi
Ground grid|Bodengitter||Rejilla en el suelo|Griglia a terra
Rising streaks|Steigende Streifen||Estelas ascendentes|Scie che salgono
Glowing footprints|Leuchtende Fußabdrücke||Huellas brillantes|Impronte luminose
Finishers on your kills|Finisher bei Kills||Remates en tus bajas|Finali sulle uccisioni
Block highlight|Block hervorheben||Resaltar bloque|Evidenzia blocco
""");
      // Einstellungen
      load("""
Preset|Vorlage||Preajuste|Preset
Color A|Farbe A||Color A|Colore A
Color B|Farbe B||Color B|Colore B
Speed|Tempo||Velocidad|Velocità
Transition (s)|Übergang (s)||Transición (s)|Transizione (s)
Brightness|Helligkeit||Brillo|Luminosità
Amount|Anzahl||Cantidad|Quantità
Colors|Farben||Colores|Colori
Blend|Mischung||Mezcla|Fusione
Opacity|Deckkraft||Opacidad|Opacità
Swirl|Verwirbelung||Remolino|Vortice
Stars|Sterne||Estrellas|Stelle
Rainbow|Regenbogen||Arcoíris|Arcobaleno
Size|Größe||Tamaño|Dimensione
Color|Farbe||Color|Colore
Planet|Planet||Planeta|Pianeta
Direction|Richtung||Dirección|Direzione
Height|Höhe||Altura|Altezza
Ring|Ring||Anillo|Anello
Moon|Mond||Luna|Luna
Spin|Drehung||Giro|Rotazione
Background|Hintergrund||Fondo|Sfondo
Hat|Hut||Gorro|Cappello
Y Offset|Höhenversatz||Ajuste vertical|Scostamento Y
Other Players|Andere Spieler||Otros jugadores|Altri giocatori
First Person|Ich-Perspektive||Primera persona|Prima persona
Emote|||Gesto|Emote
Duration (s)|Dauer (s)||Duración (s)|Durata (s)
Play Emote|Emote abspielen||Usar gesto|Avvia emote
Key V|Taste V||Tecla V|Tasto V
Key N|Taste N||Tecla N|Tasto N
Test V|V testen||Probar V|Prova V
Test N|N testen||Probar N|Prova N
Flap Speed|Flügeltempo||Velocidad de aleteo|Velocità delle ali
Orbs|Kugeln||Orbes|Sfere
Radius|Radius||Radio|Raggio
Font|Schrift||Fuente|Carattere
Animation|||Animación|Animazione
Placement|Platzierung||Ubicación|Posizionamento
Text Color|Textfarbe||Color del texto|Colore testo
Active Color|Aktive Farbe||Color activo|Colore attivo
Shadow|Schatten||Sombra|Ombra
Through Blocks|Durch Blöcke||A través de bloques|Attraverso i blocchi
Next Line|Nächste Zeile||Siguiente línea|Riga successiva
Distance|Abstand||Distancia|Distanza
Yaw|Winkel||Ángulo|Angolo
Sync Offset (ms)|Sync-Versatz (ms)||Desfase (ms)|Sfasamento (ms)
World Distance|Abstand in der Welt||Distancia en el mundo|Distanza nel mondo
World Height|Höhe in der Welt||Altura en el mundo|Altezza nel mondo
Move When Farther|Versetzen ab||Mover si supera|Sposta oltre
Face Player|Zum Spieler drehen||Mirar al jugador|Rivolto al giocatore
3D Depth|3D-Tiefe||Profundidad 3D|Profondità 3D
Spotify Login|Spotify-Anmeldung||Iniciar sesión Spotify|Accesso Spotify
Status im Chat||Status in chat|Estado en el chat|Stato in chat
Place Lyrics Here|Songtext hier platzieren||Colocar letra aquí|Posiziona testo qui
Intensity|Stärke||Intensidad|Intensità
Hit Height|Trefferhöhe||Altura del golpe|Altezza colpo
Design|||Diseño|
Color Mode|Farbmodus||Modo de color|Modalità colore
Segments|Segmente||Segmentos|Segmenti
Outline|Umriss||Contorno|Contorno
Mode|Modus||Modo|Modalità
Rainbow Particles|Regenbogen-Partikel||Partículas arcoíris|Particelle arcobaleno
Length|Länge||Longitud|Lunghezza
Width|Breite||Anchura|Larghezza
Particle Size|Partikelgröße||Tamaño de partícula|Dimensione particelle
Style|Stil||Estilo|Stile
Show RMB|Rechtsklick zeigen||Mostrar clic derecho|Mostra tasto destro
Mouse Buttons|Maustasten||Botones del ratón|Tasti del mouse
Spacebar|Leertaste||Barra espaciadora|Barra spaziatrice
Gap|Abstand||Separación|Spazio
Thickness|Dicke||Grosor|Spessore
Theme|Design||Tema|Tema
Accent|Akzentfarbe||Color de acento|Colore principale
Rainbow Accent|Regenbogen-Akzent||Acento arcoíris|Accento arcobaleno
Panel Opacity|Panel-Deckkraft||Opacidad del panel|Opacità pannello
Corner Radius|Eckenrundung||Redondeo|Arrotondamento
Menu Background|Menü-Hintergrund||Fondo del menú|Sfondo del menu
Darken Background|Hintergrund abdunkeln||Oscurecer fondo|Scurisci sfondo
Menu Size|Menügröße||Tamaño del menú|Dimensione menu
Window Opacity|Fenster-Deckkraft||Opacidad de ventana|Opacità finestra
Animation Speed|Animationstempo||Velocidad de animación|Velocità animazioni
Language|Sprache||Idioma|Lingua
Load selected|Auswahl laden||Cargar selección|Carica selezionato
Save as new|Neu speichern||Guardar como nuevo|Salva come nuovo
Overwrite selected|Auswahl überschreiben||Sobrescribir selección|Sovrascrivi selezionato
""");
      // Auswahlwerte
      load("""
(keins)||(none)|(ninguno)|(nessuno)
Galaxy|Galaxie||Galaxia|Galassia
Sunset|Sonnenuntergang||Atardecer|Tramonto
Nebula|Nebel||Nebulosa|Nebulosa
Night|Nacht||Noche|Notte
Animated|Animiert||Animado|Animato
Custom|Eigene||Personalizado|Personalizzato
Winter|||Invierno|Inverno
Christmas|Weihnachten||Navidad|Natale
Ocean|Ozean||Océano|Oceano
Blood Moon|Blutmond||Luna de sangre|Luna di sangue
Toxic|Giftig||Tóxico|Tossico
Sunrise|Sonnenaufgang||Amanecer|Alba
Emerald|Smaragd||Esmeralda|Smeraldo
Midnight|Mitternacht||Medianoche|Mezzanotte
Cotton Cloud|Wattewolke||Nube de algodón|Nuvola di cotone
Rainbow Fade|Regenbogenverlauf||Degradado arcoíris|Sfumatura arcobaleno
Peach|Pfirsich||Melocotón|Pesca
Lavender|Lavendel||Lavanda|Lavanda
Mint|Minze||Menta|Menta
Ruby|Rubin||Rubí|Rubino
Sapphire|Saphir||Zafiro|Zaffiro
Golden Hour|Goldene Stunde||Hora dorada|Ora d'oro
Twilight|Dämmerung||Crepúsculo|Crepuscolo
Tropical|Tropisch||Tropical|Tropicale
Storm|Sturm||Tormenta|Tempesta
Deep Space|Weltall||Espacio profundo|Spazio profondo
Sunset Dream|Abendtraum||Sueño del atardecer|Sogno al tramonto
Cotton Candy|Zuckerwatte||Algodón de azúcar|Zucchero filato
Fire|Feuer||Fuego|Fuoco
Ice|Eis||Hielo|Ghiaccio
Soft|Weich||Suave|Morbido
Glow|Leuchtend||Brillante|Luminoso
Violet|Violett||Violeta|Viola
Earth|Erde||Tierra|Terra
Mars|||Marte|Marte
Gold|||Oro|Oro
Crown|Krone||Corona|Corona
Top Hat|Zylinder||Sombrero de copa|Cilindro
Wizard|Zauberer||Mago|Mago
Santa|Weihnachtsmann||Papá Noel|Babbo Natale
Party|||Fiesta|Festa
Cowboy|||Vaquero|
Straw|Strohhut||Paja|Paglia
Propeller|||Hélice|Elica
Graduation|Doktorhut||Graduación|Laurea
Cat Ears|Katzenohren||Orejas de gato|Orecchie da gatto
Bunny Ears|Hasenohren||Orejas de conejo|Orecchie da coniglio
Devil Horns|Teufelshörner||Cuernos de diablo|Corna da diavolo
Viking|Wikinger||Vikingo|Vichingo
Flower Crown|Blumenkranz||Corona de flores|Corona di fiori
Original|||Original|Originale
Love|Liebe||Amor|Amore
Laugh|Lachen||Risa|Risata
Angry|Wütend||Enfado|Arrabbiato
Sad|Traurig||Triste|Triste
Sleep|Schlafen||Dormir|Sonno
Confused|Verwirrt||Confusión|Confuso
Music|Musik||Música|Musica
Star Power|Sternenkraft||Poder estelar|Potere stellare
Disco|||Discoteca|
Heart Burst|Herzexplosion||Estallido de corazones|Cuori esplosivi
Fairy Dance|Feentanz||Danza de hadas|Danza delle fate
Flower Burst|Blütenexplosion||Explosión floral|Esplosione di fiori
Rainbow Pillar|Regenbogensäule||Pilar arcoíris|Colonna arcobaleno
Default|Standard||Predeterminado|Predefinito
Rise|Aufsteigen||Subir|Salita
Wave|Welle||Ola|Onda
Spiral|Spirale||Espiral|Spirale
Fade|Einblenden||Fundido|Dissolvenza
World|Welt||Mundo|Mondo
Follow|Folgen||Seguir|Segui
Fixed|Fest||Fijo|Fisso
Burst|Explosion||Estallido|Esplosione
Sparks|Funken||Chispas|Scintille
Fountain|Fontäne||Fuente|Fontana
Confetti|Konfetti||Confeti|Coriandoli
Snow|Schnee||Nieve|Neve
Implosion|||Implosión|Implosione
Double Ring|Doppelring||Doble anillo|Doppio anello
Beam|Strahl||Haz|Raggio
Cone|Kegel||Cono|Cono
Dome|Kuppel||Cúpula|Cupola
Layered|Gestuft||Capas|A strati
Static|Einfarbig||Fijo|Fisso
Gradient|Verlauf||Degradado|Sfumatura
Particle|Partikel||Partícula|Particella
Fireflies|Glühwürmchen||Luciérnagas|Lucciole
Cross|Kreuz||Cruz|Croce
Dot|Punkt||Punto|Punto
Square|Quadrat||Cuadrado|Quadrato
Orchid|Orchidee||Orquídea|Orchidea
Game|Spiel||Juego|Gioco
Small|Klein||Pequeño|Piccolo
Medium|Mittel||Mediano|Medio
Large|Groß||Grande|Grande
Auto||||
""");
   }
}
