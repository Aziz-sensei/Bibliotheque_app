package model;

import java.util.ArrayList;
import java.util.List;

public class Livre {
    private int id;
    private String isbn;
    private String titre;
    private String auteur;
    private String editeur;
    private int anneePublication;
    private String genre;
    private int nbPages;
    private List<Exemplaire> exemplaires;

    public Livre(int id, String isbn, String titre, String auteur, String editeur,
                 int anneePublication, String genre, int nbPages) {
        this.id = id;
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.editeur = editeur;
        this.anneePublication = anneePublication;
        this.genre = genre;
        this.nbPages = nbPages;
        this.exemplaires = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getIsbn() { return isbn; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public String getEditeur() { return editeur; }
    public int getAnneePublication() { return anneePublication; }
    public String getGenre() { return genre; }
    public int getNbPages() { return nbPages; }
    public List<Exemplaire> getExemplaires() { return exemplaires; }

    public void addExemplaire(Exemplaire exemplaire) { exemplaires.add(exemplaire); }

    public int getNbExemplairesDisponibles() {
        return (int) exemplaires.stream().filter(Exemplaire::isDisponible).count();
    }

    public int getNbExemplairesTotal() { return exemplaires.size(); }

    @Override
    public String toString() {
        return "Livre{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", auteur='" + auteur + '\'' +
                ", disponible=" + getNbExemplairesDisponibles() +
                '/' + getNbExemplairesTotal() +
                '}';
    }
}
