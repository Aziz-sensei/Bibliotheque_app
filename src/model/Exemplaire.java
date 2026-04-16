package model;

public class Exemplaire {
    private int id;
    private String isbn;
    private boolean disponible;
    private String localisation;
    private String etat;

    public Exemplaire(int id, String isbn, String localisation) {
        this.id = id;
        this.isbn = isbn;
        this.localisation = localisation;
        this.disponible = true;
        this.etat = "Bon";
    }

    public int getId() { return id; }
    public String getIsbn() { return isbn; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public String getLocalisation() { return localisation; }
    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    @Override
    public String toString() {
        return "Exemplaire{" +
                "id=" + id +
                ", isbn='" + isbn + '\'' +
                ", disponible=" + disponible +
                ", localisation='" + localisation + '\'' +
                '}';
    }
}
