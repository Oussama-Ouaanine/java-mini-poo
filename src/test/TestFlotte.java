package test;

import gestion.GestionFlotte;
import vehicule.*;

import java.util.Scanner;

public class TestFlotte {
    public static void main(String[] args) {
        GestionFlotte gestion = new GestionFlotte();
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(java.util.Locale.US); // Pour accepter toujours les points au lieu des virgules pour les décimales
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n=== GESTION DE FLOTTE DE VÉHICULES ===");
            System.out.println("1. Ajouter une voiture");
            System.out.println("2. Ajouter une moto");
            System.out.println("3. Ajouter un camion");
            System.out.println("4. Supprimer un véhicule (par immatriculation)");
            System.out.println("5. Rechercher un véhicule par immatriculation");
            System.out.println("6. Rechercher des véhicules par marque");
            System.out.println("7. Afficher tous les véhicules");
            System.out.println("8. Afficher les véhicules d'une tranche d'années");
            System.out.println("9. Trier la flotte par marque");
            System.out.println("10. Afficher la vitesse moyenne de la flotte");
            System.out.println("11. Afficher le véhicule le plus rapide");
            System.out.println("12. Tester conduite (accélérer/freiner/charger)");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");

            if (!scanner.hasNextInt()) {
                System.out.println("Veuillez entrer un nombre valide.");
                scanner.next(); // clear buffer
                continue;
            }

            choix = scanner.nextInt();
            scanner.nextLine(); // consommer le retour à la ligne

            try {
                switch (choix) {
                    case 1:
                        System.out.print("Immatriculation : ");
                        String immVoiture = scanner.nextLine();
                        System.out.print("Marque : ");
                        String mrqVoiture = scanner.nextLine();
                        System.out.print("Modèle : ");
                        String modVoiture = scanner.nextLine();
                        System.out.print("Année : ");
                        int annVoiture = scanner.nextInt();
                        System.out.print("Nombre de portes : ");
                        int portes = scanner.nextInt();
                        System.out.print("Capacité du coffre (L) : ");
                        double coffre = scanner.nextDouble();
                        Voiture voiture = new Voiture(immVoiture, mrqVoiture, modVoiture, annVoiture, portes, coffre);
                        gestion.ajouterVehicule(voiture);
                        break;

                    case 2:
                        System.out.print("Immatriculation : ");
                        String immMoto = scanner.nextLine();
                        System.out.print("Marque : ");
                        String mrqMoto = scanner.nextLine();
                        System.out.print("Modèle : ");
                        String modMoto = scanner.nextLine();
                        System.out.print("Année : ");
                        int annMoto = scanner.nextInt();
                        System.out.print("A un sidecar (true/false) : ");
                        boolean sidecar = scanner.nextBoolean();
                        System.out.print("Cylindrée (cm3) : ");
                        double cylindree = scanner.nextDouble();
                        Moto moto = new Moto(immMoto, mrqMoto, modMoto, annMoto, sidecar, cylindree);
                        gestion.ajouterVehicule(moto);
                        break;

                    case 3:
                        System.out.print("Immatriculation : ");
                        String immCamion = scanner.nextLine();
                        System.out.print("Marque : ");
                        String mrqCamion = scanner.nextLine();
                        System.out.print("Modèle : ");
                        String modCamion = scanner.nextLine();
                        System.out.print("Année : ");
                        int annCamion = scanner.nextInt();
                        System.out.print("Charge maximale (t) : ");
                        double chargeMax = scanner.nextDouble();
                        Camion camion = new Camion(immCamion, mrqCamion, modCamion, annCamion, chargeMax);
                        gestion.ajouterVehicule(camion);
                        break;

                    case 4:
                        System.out.print("Immatriculation à supprimer : ");
                        String immSup = scanner.nextLine();
                        gestion.supprimerVehicule(immSup);
                        break;

                    case 5:
                        System.out.print("Immatriculation à rechercher : ");
                        String immRech = scanner.nextLine();
                        gestion.rechercherParImmatriculation(immRech);
                        break;

                    case 6:
                        System.out.print("Marque à rechercher : ");
                        String mrqRech = scanner.nextLine();
                        gestion.rechercherParMarque(mrqRech);
                        break;

                    case 7:
                        gestion.afficherTousVehicules();
                        break;

                    case 8:
                        System.out.print("Année min : ");
                        int anneeMin = scanner.nextInt();
                        System.out.print("Année max : ");
                        int anneeMax = scanner.nextInt();
                        gestion.afficherVehiculesParAnnee(anneeMin, anneeMax);
                        break;

                    case 9:
                        gestion.trierParMarque();
                        break;

                    case 10:
                        gestion.vitesseMoyenneFlotte();
                        break;

                    case 11:
                        gestion.getVehiculeLePlusRapide();
                        break;
                    
                    case 12:
                        System.out.print("Immatriculation du véhicule à conduire : ");
                        String immCond = scanner.nextLine();
                        Vehicule vCond = gestion.rechercherParImmatriculation(immCond);
                        if(vCond != null) {
                            vCond.demarrer();
                            System.out.print("Combien km/h accélérer ? : ");
                            vCond.accelerer(scanner.nextDouble());
                            System.out.print("Combien km/h freiner ? : ");
                            vCond.freiner(scanner.nextDouble());
                            
                            if (vCond instanceof Voiture) {
                                ((Voiture)vCond).klaxonner();
                            } else if (vCond instanceof Moto) {
                                ((Moto)vCond).faireWheelie();
                            } else if (vCond instanceof Camion) {
                                System.out.print("Combien de tonnes à charger ? : ");
                                ((Camion)vCond).charger(scanner.nextDouble());
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (VehiculeException e) {
                System.out.println("Erreur: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erreur de saisie. Recommencez.");
                scanner.nextLine(); // Clear buffer in case of error
            }
        }
        scanner.close();
    }
}
