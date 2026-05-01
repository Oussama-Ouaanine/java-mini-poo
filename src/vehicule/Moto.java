package vehicule;

public class Moto extends Vehicule {
    private boolean aSidecar;
    private double cylindree;

    public Moto(String immatriculation, String marque, String modele, int annee, boolean aSidecar, double cylindree) {
        super(immatriculation, marque, modele, annee);
        this.aSidecar = aSidecar;
        this.cylindree = cylindree;
    }

    public void faireWheelie() {
        System.out.println("La moto fait une roue avant !");
    }

    @Override
    public void demarrer() {
        System.out.println("La moto " + immatriculation + " démarre en faisant vrombir le moteur.");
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
        System.out.println("--- Information Moto ---");
        System.out.println("Immatriculation : " + immatriculation);
        System.out.println("Marque : " + marque);
        System.out.println("Modèle : " + modele);
        System.out.println("Année : " + annee);
        System.out.println("Vitesse : " + vitesseActuelle + " km/h");
        System.out.println("A un side-car : " + (aSidecar ? "Oui" : "Non"));
        System.out.println("Cylindrée : " + cylindree + " cm3");
    }

    public boolean isASidecar() { return aSidecar; }
    public void setASidecar(boolean aSidecar) { this.aSidecar = aSidecar; }

    public double getCylindree() { return cylindree; }
    public void setCylindree(double cylindree) { this.cylindree = cylindree; }
}
