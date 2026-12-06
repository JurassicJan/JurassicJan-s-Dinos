# Spinosaurus (Fabric, Minecraft 26.3)

- Spawnt in Fluss-Biomen (`minecraft:river`), am Ufer oder im flachen Wasser, in neu erkundeten Gebieten am haeufigsten
- Spawn-Ei im Kreativmenue; Befehl: `/summon spinosaurus:spinosaurus`
- Animationen: Stand (im Stehen), Roar (Ziel entdeckt / gelegentlich), Attack (Biss)
- Eigener Bruell-Sound (`sounds/entity/spinosaurus_roar.ogg`)
- Greift Spieler an, die naeher als 10 Bloecke kommen, und wehrt sich

## Bauen
Auf GitHub: Dateien ins Repository hochladen (inklusive `.github`), Tab "Actions", Artefakt `spinosaurus` herunterladen.
Lokal (JDK 25, Gradle 9.7.1): `gradle build`, das Jar liegt in `build/libs/`.

Benoetigt Fabric Loader und Fabric API.

## Groesse
- Spinosaurus: 5 Bloecke hoch, 14 Bloecke lang
- Gallilimus: 3 Bloecke hoch

## Gallilimus
- Spawnt in Herden (2 bis 4) in Ebenen und Sonnenblumenebenen
- Animationen: Stand, Eat (auf Gras), Roar (gelegentlich), Run (beim Laufen, mit Staubwolken beim Rennen)
- Eigener Ruf-Sound; ruft auch manchmal waehrend des Rennens
- Flieht vor dem Spinosaurus und wenn er verletzt wird
- `/summon spinosaurus:gallilimus`

## Gate Block
- Schiebetor, 3 breit und 2 hoch. Rechtsklick: gleitet 3 Bloecke nach rechts, erneuter Rechtsklick: zurueck
- Im Kreativmenue unter Funktionsbloecke, oder `/give @s spinosaurus:gate_block`
- Rezept: Stein in den Ecken, Eisenbarren an den Seiten, Redstone in der Mitte

## Zaun
- Zaunpfosten: ueberall platzierbar, hoechstens 4 uebereinander
- Zaungitter (Item): ersten Pfosten anklicken, dann den zweiten. Gerade Linie, hoechstens 10 Bloecke dazwischen, 1 Gitter pro Block

## Deko
- Hammond-Statue (`/give @s spinosaurus:hammond_statue`), braucht 2 Bloecke Hoehe
- Hammonds Gehstock (`/give @s spinosaurus:walking_stick`)
- Bei gestapelten Zaunpfosten hat nur der oberste die Lampe
- Zaungitter geht auch diagonal: beide Pfosten gleich weit in x und z entfernt (45 Grad)

## Compsognathus
- Spawnt in Rudeln von 4 bis 5 in Taiga-Biomen (Taiga, Schnee-Taiga, alte Kiefern- und Fichtentaiga)
- Animationen: Stand, Run, Attack; jagt Huehner und Kaninchen, das Rudel wehrt sich gemeinsam
- `/summon spinosaurus:compsognathus`

## Nasutoceratops

- Spawnt in Wäldern (Forest, Birch Forest, Dark Forest) in Gruppen von 2-3 Tieren.
- Zähmen: Mit beliebigen Blättern rechtsklicken (Chance 1/3 pro Blatt). Gezähmte Tiere heilt man ebenfalls mit Blättern.
- Kiste: Mit einer Kiste in der Hand auf das gezähmte Tier rechtsklicken - die Kiste erscheint auf dem Rücken.
- Inventar: Schleichen (Shift) + Rechtsklick öffnet die Kiste mit 27 Slots. Beim Tod fallen Kiste und Inhalt.
- Reiten: Rechtsklick ohne Item (nur der Besitzer). Steuerung wie bei anderen Reittieren, Kamera gibt die Richtung vor.
- Test: `/summon spinosaurus:nasutoceratops`
