package model;

public class Caisse {
    private double solde;
    private double montantAmendes;

    public Caisse() {
        this.solde = 0;
        this.montantAmendes = 0;
    }

    public double getSolde() { return solde; }
    public double getMontantAmendes() { return montantAmendes; }

    public void ajouterAmende(double montant) {
        this.montantAmendes += montant;
        this.solde += montant;
    }

    public void payerAmende(double montant) {
        if (montant <= montantAmendes) {
            this.montantAmendes -= montant;
            this.solde -= montant;
        }
    }

    public double getAmendeParJour() { return 0.50; }
}
