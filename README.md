# Ghost Net Fishing

Eine Java-basierte Webanwendung zur Verwaltung und Meldung von Geisternetzen (Ghost Nets). Diese Anwendung wurde im Rahmen des Studiums an der IU für den Kurs Programmierung von Webanwendungsoberflächen entwickelt. 

## Voraussetzungen

Um das Projekt bauen und ausführen zu können, wird folgende Software benötigt:

1. **Java Development Kit (JDK) 17** 
2. **Apache Maven** 
3. **MySQL Server** 
4. **Application Server** (z. B. [WildFly 27+](https://www.wildfly.org/))

## Installation 

1. **Datenbank vorbereiten:**
   Der MySQL-Server muss gestartet werden und die für das Projekt benötigte Datenbank erstellt werden.

2. **Projekt kompilieren:**
   Terminal öffnen (oder die Eingabeaufforderung) im Hauptverzeichnis des Projekts (dort wo die `pom.xml` liegt) und folgenden Befehl ausführen:
   ```bash
   mvn clean package
   ```
   Dieser Befehl lädt alle Abhängigkeiten herunter und erstellt im Ordner `target/` die Datei `ghost-net-fishing.war`.

## Ausführung 

1. **Applikation deployen:**
   Die generierte `ghost-net-fishing.war` aus dem `target/` Ordner in das Deployment-Verzeichnis des Application Servers kopieren:
   * Bei **WildFly**: Kopiere die Datei in den Ordner `standalone/deployments/`.

2. **Server starten:**
   Den Application Server starten (z. B. bei WildFly über die Datei `bin/standalone.bat` bzw. `bin/standalone.sh`).

3. **Im Browser öffnen:**
   Sobald der Server das Deployment erfolgreich abgeschlossen hat, kann die Anwendung im Browser über folgende URL aufrufen werden: 
   
   **http://localhost:8080/ghost-net-fishing**

