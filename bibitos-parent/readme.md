# BibitOS
Hexagonale Architektur, Multi-Module, Spring Boot, Docker, PostgreSQL, Udemy Chád Darby

## Installation
1. Im Hauptverzeichnis den Ordner `secrets` erstellen.
   1. `db_pass.txt`: einzeiliges Passwort
   2. `db_user.txt`: einzeiliger Nutzername
4. Im Hauptverzeichnis die Datei `.env` erstellen.
   1. `DB_PASS=` Passwort aus `1.i`
   2. `DB_USER=` Nutzername aus `1.ii`
   3. `DB_URL=jdbc:postgresql://localhost:5432/db`
8. `docker compose up -d` im Hauptverzeichnis ausführen.
9. Applikation starten