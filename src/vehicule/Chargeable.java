package vehicule;

public interface Chargeable {
    void charger(double poids) throws VehiculeException;
    void decharger(double poids) throws VehiculeException;
}
