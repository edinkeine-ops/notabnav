# NoTabNav

Fabric-Clientmod für Minecraft **26.4.1**. Die Mod soll verhindern, dass TAB in Inventaren den Tastaturfokus auf Slots (z. B. den Helm-Slot) verschiebt. Der normale TAB-Keybind soll nicht durch eine Fokusnavigation abgefangen werden.

## Voraussetzungen

- Minecraft 26.4.1
- Fabric Loader 0.20.1 oder neuer für 26.4.1
- **JDK 25** (nicht nur eine normale Java-Runtime)
- IntelliJ IDEA Community Edition

## Projekt lokal öffnen und bauen

1. ZIP entpacken, z. B. nach `C:\MinecraftMods\NoTabNav`. Nicht in den `.minecraft\mods`-Ordner entpacken.
2. IntelliJ IDEA öffnen und **Open** auswählen.
3. Den Ordner `NoTabNav` auswählen – darin müssen `settings.gradle` und `build.gradle` liegen.
4. Falls IntelliJ fragt, **Trust Project** und anschließend **Load Gradle Project** auswählen.
5. JDK 25 installieren und in IntelliJ einstellen: **File → Project Structure → SDKs**. Danach unter **File → Settings → Build, Execution, Deployment → Build Tools → Gradle** als **Gradle JVM** JDK 25 auswählen.
6. In den Gradle-Einstellungen als Gradle-Version **9.8.0** verwenden. Falls IntelliJ eine Gradle-Installation verlangt, Gradle 9.8.0 installieren und den Installationsordner auswählen.
7. Warten, bis Gradle fertig synchronisiert hat. Beim ersten Mal werden Minecraft und Bibliotheken heruntergeladen; das kann dauern.
8. Rechts das **Gradle**-Fenster öffnen → **Tasks → build → build** doppelklicken.
9. Die fertige Mod-JAR liegt danach in `build/libs/`.

## Mod in Minecraft installieren

1. Eine Minecraft-26.4.1-Installation mit Fabric Loader starten.
2. Die Datei `build/libs/notabnav-1.0.0.jar` in den `mods`-Ordner dieser Installation kopieren.
3. Minecraft über das Fabric-Profil starten.

## Auf GitHub hochladen

1. Auf GitHub ein neues, leeres Repository erstellen, z. B. `NoTabNav`.
2. Im Repository **Add file → Upload files** auswählen.
3. Den Inhalt dieses Projektordners hochladen (nicht den übergeordneten ZIP-Ordner als einzelne Datei).
4. **Commit changes** drücken.
5. Der Workflow unter **Actions → Build** baut das Projekt automatisch. Die JAR findest du im erfolgreichen Workflow unter **Artifacts**.

Die Ordner `.gradle`, `build` und `.idea` musst du nicht hochladen; sie werden lokal erzeugt und sind durch `.gitignore` ausgeschlossen.

## Was macht der Code?

- `ScreenMixin.java`: greift in die Minecraft-Screen-Eingabe ein und blockiert TAB-Fokusnavigation in Container-Inventaren.
- `notabnav.mixins.json`: registriert das Mixin.
- `fabric.mod.json`: beschreibt die Mod und lädt die Mixin-Konfiguration.
- `build.gradle` / `gradle.properties`: konfigurieren Fabric Loom, Minecraft, Java und den Build.

## Testhinweis

Das Projekt ist für Minecraft 26.4.1 und Java 25 konfiguriert. In dieser Umgebung konnte kein echter Minecraft-Build bzw. Ingame-Test ausgeführt werden. Teste nach dem Build zuerst ein normales Inventar und eine Truhe. Falls TAB weiterhin den Fokus verschiebt, muss der konkrete 26.4.1-Eingabepfad angepasst werden.
