# Gestion de Flotte de Véhicules

Une application console simple en Java pour gérer une flotte de véhicules, développée dans le cadre d'un mini-projet scolaire.

## Structure du Projet
- `src/` : Code source Java (`vehicule/`, `gestion/`, `test/`).
- `bin/` : Dossier contenant les fichiers compilés (`.class`).
- `doc/` : Contient le rapport du projet et les consignes.

## Comment compiler et exécuter

### Prérequis
- Avoir Java (JDK) installé (version 8 ou supérieure).

### Compilation
Ouvrez un terminal dans le répertoire racine du projet et lancez :
```bash
javac -d bin src/vehicule/*.java src/gestion/*.java src/test/*.java
```

### Exécution
```bash
java -cp bin test.TestFlotte
```
