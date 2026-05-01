package vehicule;

public class Voiture extends Vehicule {
    private int nbPortes;
    private double capaciteCoffre;

    public Voiture(String immatriculation, String marque, String modele, int annee, int nbPortes, double capaciteCoffre) {
        super(immatriculation, marque, modele, annee);
        this.nbPortes = nbPortes;
        this.capaciteCoffre = capaciteCoffre;
    }

    public void klaxonner() {
        System.out.println("Tut tut !");
    }

    @Override
    public void demarrer() {
        System.out.println("La voiture " + immatriculation + " démarre.");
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
        System.out.println("--- Information Voiture ---");
        System.out.println("Immatriculation : " + immatriculation);
        System.out.println("Marque : " + marque);
        System.out.println("Modèle : " + modele);
        System.out.println("Année : " + annee);
        System.out.println("Vitesse : " + vitesseActuelle + " km/h");
        System.out.println("Nombre de portes : " + nbPortes);
        System.out.println("Capacité coffre : " + capaciteCoffre + " L");
    }

    public int getNbPortes() { return nbPortes; }
    public void setNbPortes(int nbPortes) { this.nbPortes = nbPortes; }

    public double getCapaciteCoffre() { return capaciteCoffre; }
    public void setCapaciteCoffre(double capaciteCoffre) { this.capaciteCoffre = capaciteCoffre; }
}
