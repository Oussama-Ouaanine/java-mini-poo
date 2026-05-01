package vehicule;

public class Camion extends Vehicule implements Chargeable {
    private double chargeMaximale;
    private double chargeActuelle;

    public Camion(String immatriculation, String marque, String modele, int annee, double chargeMaximale) {
        super(immatriculation, marque, modele, annee);
        this.chargeMaximale = chargeMaximale;
        this.chargeActuelle = 0;
    }

    @Override
    public void charger(double tonnes) throws VehiculeException {
        if (chargeActuelle + tonnes > chargeMaximale) {
            throw new VehiculeException("Transport impossible ! Poids maximum (" + chargeMaximale + "t) dépassé.");
        }
        chargeActuelle += tonnes;
        System.out.println("Charge actuelle : " + chargeActuelle + " t");
    }

    @Override
    public void decharger(double tonnes) throws VehiculeException {
        if (chargeActuelle - tonnes < 0) {
            throw new VehiculeException("Déchargement impossible, vous retirez plus que la charge actuelle !");
        }
        chargeActuelle -= tonnes;
        System.out.println("Charge actuelle après déchargement : " + chargeActuelle + " t");
    }

    @Override
    public void demarrer() {
        System.out.println("Le camion " + immatriculation + " démarre lourdement.");
    }

    @Override
    public void accelerer(double increment) {
        vitesseActuelle += increment;
        System.out.println("Vitesse actuelle : " + vitesseActuelle + " km/h");
    }

    @Override
    public void freiner(double decrement) throws VehiculeException {
        if (vitesseActuelle - decrement < 0) {
            throw new VehiculeException("Le freinage rendrait la vitesse négative !");
        }
        vitesseActuelle -= decrement;
        System.out.println("Vitesse actuelle après freinage : " + vitesseActuelle + " km/h");
    }

    @Override
    public void afficherInfos() {
        System.out.println("--- Information Camion ---");
        System.out.println("Immatriculation : " + immatriculation);
        System.out.println("Marque : " + marque);
        System.out.println("Modèle : " + modele);
        System.out.println("Année : " + annee);
        System.out.println("Vitesse : " + vitesseActuelle + " km/h");
        System.out.println("Charge Max : " + chargeMaximale + " t");
        System.out.println("Charge Actuelle : " + chargeActuelle + " t");
    }

    public double getChargeMaximale() { return chargeMaximale; }
    public void setChargeMaximale(double chargeMaximale) { this.chargeMaximale = chargeMaximale; }

    public double getChargeActuelle() { return chargeActuelle; }
}
