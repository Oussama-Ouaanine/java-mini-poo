package vehicule;

public abstract class Vehicule {
    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int annee;
    protected double vitesseActuelle;
    protected static int nbVehicules = 0;

    // Constructeur principal
    public Vehicule(String immatriculation, String marque, String modele, int annee) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.vitesseActuelle = 0.0;
        nbVehicules++;
    }

    // Constructeur de copie
    public Vehicule(Vehicule autre) {
        this(autre.immatriculation, autre.marque, autre.modele, autre.annee);
        this.vitesseActuelle = autre.vitesseActuelle;
    }

    // Méthodes abstraites
    public abstract void demarrer();
    public abstract void accelerer(double increment);
    public abstract void freiner(double decrement) throws VehiculeException;
    public abstract void afficherInfos();

    // Getters et Setters pour l'encapsulation
    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }

    public double getVitesseActuelle() { return vitesseActuelle; }
    public void setVitesseActuelle(double vitesseActuelle) { this.vitesseActuelle = vitesseActuelle; }

    public static int getNbVehicules() { return nbVehicules; }

    @Override
    public String toString() {
        return "Vehicule{" +
                "immatriculation='" + immatriculation + '\'' +
                ", marque='" + marque + '\'' +
                ", modele='" + modele + '\'' +
                ", annee=" + annee +
                ", vitesseActuelle=" + vitesseActuelle +
                " km/h}";
    }
}
