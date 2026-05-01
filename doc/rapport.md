# Rapport du Mini-Projet : Gestion de flotte de véhicules

## Introduction
Ce rapport présente le travail réalisé dans le cadre du mini-projet de Programmation Orientée Objet (POO) en Java. L'objectif principal de ce projet était de concevoir et développer une application console permettant de gérer une flotte de véhicules diversifiés (voitures, motos, camions). 

La réalisation de cette application a demandé la mise en œuvre de plusieurs concepts fondamentaux de la POO, tels que l'abstraction, l'encapsulation, l'héritage, le polymorphisme, l'utilisation d'interfaces, ainsi que la gestion rigoureuse des collections et des exceptions. L'approche choisie se veut didactique, avec un code simple, lisible, et structuré logiquement.

## Architecture et Structure du Projet
Pour garantir une bonne séparation des responsabilités et faciliter la compréhension du code, nous avons divisé le projet en trois packages distincts :
- **`vehicule`** : Contient toute la logique métier des engins. On y retrouve la classe abstraite `Vehicule`, les classes instanciables `Voiture`, `Moto` et `Camion`, ainsi que l'interface `Chargeable` et l'exception métier `VehiculeException`.
- **`gestion`** : Regroupe la logique de traitement et d'organisation des données. La classe `GestionFlotte` sert de point central pour interagir avec la collection de véhicules (ajout, recherche, tri, affichage).
- **`test`** : Comporte le point d'entrée du programme (`TestFlotte`) gérant les interactions avec l'utilisateur via la console et le menu interactif.

## Choix de conception

### Héritage et Abstraction
Le principe d'abstraction a été appliqué via la création d'une super-classe mère `Vehicule`. Celle-ci a été déclarée abstraite (`abstract`) car il est illogique d'instancier un véhicule générique ; la flotte ne peut être composée que de véhicules concrets. Cette classe factorise tous les attributs communs (immatriculation, marque, modèle, année et vitesse actuelle) ainsi que leurs getters/setters, réduisant massivement la duplication de code. Les méthodes telles que `demarrer()`, `accelerer()` et `freiner()` y sont définies comme abstraites pour imposer aux sous-classes (Voiture, Moto, Camion) de fournir leur propre implémentation spécifique.

### Interfaces pour des comportements transversaux
Nous avons introduit l'interface `Chargeable` contenant les signatures des méthodes `charger(double poids)` et `decharger(double poids)`. Seul le `Camion` l'implémente. L'intérêt d'une interface plutôt que d'une méthode classique dans la classe mère réside dans sa flexibilité : si le projet évolue pour inclure des éléments qui ne sont pas des objets roulants motorisés mais qui peuvent transporter des charges (comme une remorque), ils pourront aussi implémenter `Chargeable` indépendamment de l'héritage de `Vehicule`.

### Encapsulation stricte
L'encapsulation a été respectée partout dans le projet. Les attributs métiers sont masqués derrière des modificateurs `private` (dans les classes filles) ou `protected` (dans la classe mère, pour permettre l'accès direct aux éléments descendants). Aucun membre n'est public.

### Polymorphisme et Collections
L'utilisation de la liste `ArrayList<Vehicule>` illustre parfaitement le polymorphisme. La liste stocke des instances enfant (Voiture, Moto, Camion) mais les traite sous leur forme parente (`Vehicule`). Lors de l'appel d'une méthode complexe, Java utilise la *liaison tardive* (late binding).

### Gestion robuste des exceptions
Afin d'éviter tout dysfonctionnement silencieux, nous avons créé une exception métier : `VehiculeException`. Elle est déclenchée lors :
- De la création ou l'ajout d'un véhicule ayant une plaque d'immatriculation déjà enregistrée dans la flotte.
- D'un freinage qui conduirait à une vitesse théorique négative.
- D'une tentative de chargement de poids excédant la capacité maximale spécifiée pour un `Camion`.

## Difficultés rencontrées et solutions apportées

### La saisie utilisateur avec Scanner
L'une des difficultés les plus courantes en Java pour des projets consoles réside dans le composant `Scanner`. Lorsqu'on mélange des lectures de nombres (`nextInt()`) et de texte (`nextLine()`), le buffer peut poser problème. 
**Solution :** Nous avons mis un point d'honneur à systématiquement vider le tampon d'entrée en ajoutant un `scanner.nextLine()` immédiat après chaque saisie mathématique.

### Format régional des nombres à décimales
Une erreur est survenue lors de la saisie de poids avec des nombres décimaux en console. Les systèmes (comme Windows en français) exigent une virgule, provoquant une erreur avec un point.
**Solution :** Le comportement du `Scanner` a été standardisé en le combinant avec `scanner.useLocale(java.util.Locale.US);`.

### Filtrage lors du Downcasting
Il a été difficile d'utiliser des méthodes propres aux classes enfants (comme `klaxonner()` ou `charger()`) avec la méthode de test en interagissant avec l'objet père retourné par la liste.
**Solution :** L'opération `instanceof` couplée au Downcasting sécurisé (`(Voiture)vCond`) a permis l'accès ciblé et stable à ces fonctions.

## Conclusion
Ce projet a été une excellente opportunité de structurer un code purement Objet depuis la feuille blanche. En instaurant une hiérarchie riche (Véhicule, Voiture, Moto, Camion) et un système interactif rigoureux, il met en pratique avec efficacité tous les grands principes exigés. La manipulation conjointe des `ArrayList`, des classes abstraites, d'interfaces additionnelles, et des `try/catch` renforce les bonnes pratiques de programmation.
