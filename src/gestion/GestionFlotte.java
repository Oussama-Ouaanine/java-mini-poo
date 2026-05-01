package gestion;

import vehicule.Vehicule;
import vehicule.VehiculeException;
import vehicule.Voiture;
import vehicule.Moto;
import vehicule.Camion;

import java.util.ArrayList;
import java.util.Comparator;

public class GestionFlotte {
    private ArrayList<Vehicule> flotte;

    public GestionFlotte() {
        flotte = new ArrayList<>();
    }

    public void ajouterVehicule(Vehicule v) throws VehiculeException {
        for (Vehicule vehicule : flotte) {
            if (vehicule.getImmatriculation().equalsIgnoreCase(v.getImmatriculation())) {
                throw new VehiculeException("L'immatriculation " + v.getImmatriculation() + " existe déjà !");
            }
        }
        flotte.add(v);
        System.out.println("Véhicule ajouté : " + v.getImmatriculation());
    }

    public boolean supprimerVehicule(String immatriculation) {
        for (int i = 0; i < flotte.size(); i++) {
            if (flotte.get(i).getImmatriculation().equalsIgnoreCase(immatriculation)) {
                flotte.remove(i);
                System.out.println("Véhicule supprimé");
                return true;
            }
        }
        System.out.println("Immatriculation non trouvée");
        return false;
    }

    public Vehicule rechercherParImmatriculation(String immat) {
        for (Vehicule v : flotte) {
            if (v.getImmatriculation().equalsIgnoreCase(immat)) {
                v.afficherInfos();
                return v;
            }
        }
        System.out.println("Aucun véhicule avec cette immatriculation");
        return null;
    }

    public ArrayList<Vehicule> rechercherParMarque(String marque) {
        ArrayList<Vehicule> resultats = new ArrayList<>();
        for (Vehicule v : flotte) {
            if (v.getMarque().equalsIgnoreCase(marque)) {
                resultats.add(v);
            }
        }

        if (resultats.isEmpty()) {
            System.out.println("Aucun véhicule de cette marque");
        } else {
            for (Vehicule v : resultats) {
                System.out.println(v.toString());
            }
        }
        return resultats;
    }

    public void afficherTousVehicules() {
        if (flotte.isEmpty()) {
            System.out.println("Aucun véhicule enregistré.");
            return;
        }
        for (Vehicule v : flotte) {
            String type = "Véhicule";
            if (v instanceof Voiture) type = "Voiture";
            else if (v instanceof Moto) type = "Moto";
            else if (v instanceof Camion) type = "Camion";
            
            System.out.println(type + " - " + v.toString());
        }
    }

    public void afficherVehiculesParAnnee(int anneeMin, int anneeMax) {
        System.out.println("Véhicules des années " + anneeMin + " à " + anneeMax + " :");
        for (Vehicule v : flotte) {
            if (v.getAnnee() >= anneeMin && v.getAnnee() <= anneeMax) {
                System.out.println(v.toString());
            }
        }
    }

    public void trierParMarque() {
        flotte.sort(new Comparator<Vehicule>() {
            @Override
            public int compare(Vehicule v1, Vehicule v2) {
                return v1.getMarque().compareToIgnoreCase(v2.getMarque());
            }
        });
        System.out.println("Flotte triée par marque.");
    }

    public double vitesseMoyenneFlotte() {
        if (flotte.isEmpty()) return 0.0;
        
        double somme = 0;
        for (Vehicule v : flotte) {
            somme += v.getVitesseActuelle();
        }
        double moyenne = somme / flotte.size();
        System.out.println("Vitesse moyenne de la flotte : " + moyenne + " km/h");
        return moyenne;
    }

    public Vehicule getVehiculeLePlusRapide() {
        if (flotte.isEmpty()) {
            System.out.println("Aucun véhicule enregistré.");
            return null;
        }
        
        Vehicule plusRapide = flotte.get(0);
        for (Vehicule v : flotte) {
            if (v.getVitesseActuelle() > plusRapide.getVitesseActuelle()) {
                plusRapide = v;
            }
        }
        System.out.println("Véhicule le plus rapide : " + plusRapide.getImmatriculation() + " (" + plusRapide.getVitesseActuelle() + " km/h)");
        return plusRapide;
    }

    public ArrayList<Vehicule> getFlotte() {
        return flotte;
    }
}
