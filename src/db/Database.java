package db;

import model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Database {
    private static Database instance;
    private List<Livre> livres;
    private List<Membre> membres;
    private List<Emprunt> emprunts;
    private List<Exemplaire> exemplaires;
    private Caisse caisse;
    private int nextIdLivre;
    private int nextIdMembre;
    private int nextIdExemplaire;
    private int nextIdEmprunt;

    private Database() {
        this.livres = new ArrayList<>();
        this.membres = new ArrayList<>();
        this.emprunts = new ArrayList<>();
        this.exemplaires = new ArrayList<>();
        this.caisse = new Caisse();
        this.nextIdLivre = 1;
        this.nextIdMembre = 1;
        this.nextIdExemplaire = 1;
        this.nextIdEmprunt = 1;
        initDonneesTest();
    }

    private void initDonneesTest() {
        Livre l1 = new Livre(nextIdLivre++, "978-2-07-040850-4", "Les Misérables", "Victor Hugo", "Gallimard", 1862, "Roman", 1500);
        Livre l2 = new Livre(nextIdLivre++, "978-0-06-093546-7", "1984", "George Orwell", "Secker & Warburg", 1949, "Science-fiction", 328);
        Livre l3 = new Livre(nextIdLivre++, "978-0-7432-7356-5", "Le Petit Prince", "Antoine de Saint-Exupéry", "Reynal", 1943, "Conte", 96);

        Exemplaire e1 = new Exemplaire(nextIdExemplaire++, l1.getIsbn(), "Rayon A-1");
        Exemplaire e2 = new Exemplaire(nextIdExemplaire++, l1.getIsbn(), "Rayon A-1");
        Exemplaire e3 = new Exemplaire(nextIdExemplaire++, l2.getIsbn(), "Rayon B-3");
        Exemplaire e4 = new Exemplaire(nextIdExemplaire++, l3.getIsbn(), "Rayon C-2");

        l1.addExemplaire(e1);
        l1.addExemplaire(e2);
        l2.addExemplaire(e3);
        l3.addExemplaire(e4);

        this.exemplaires.add(e1);
        this.exemplaires.add(e2);
        this.exemplaires.add(e3);
        this.exemplaires.add(e4);
        this.livres.add(l1);
        this.livres.add(l2);
        this.livres.add(l3);

        Membre m1 = new Membre(nextIdMembre++, "Dupont", "Marie", "marie.dupont@email.com", "06-12-34-56-78");
        Membre m2 = new Membre(nextIdMembre++, "Martin", "Jean", "jean.martin@email.com", "06-98-76-54-32");

        this.membres.add(m1);
        this.membres.add(m2);
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public List<Livre> getLivres() { return new ArrayList<>(livres); }
    public List<Membre> getMembres() { return new ArrayList<>(membres); }
    public List<Emprunt> getEmprunts() { return new ArrayList<>(emprunts); }
    public List<Exemplaire> getExemplaires() { return new ArrayList<>(exemplaires); }
    public Caisse getCaisse() { return caisse; }

    public int getNextIdLivre() { return nextIdLivre++; }
    public int getNextIdMembre() { return nextIdMembre++; }
    public int getNextIdExemplaire() { return nextIdExemplaire++; }
    public int getNextIdEmprunt() { return nextIdEmprunt++; }

    public void addLivre(Livre livre) { livres.add(livre); }
    public void addMembre(Membre membre) { membres.add(membre); }
    public void addEmprunt(Emprunt emprunt) { emprunts.add(emprunt); }
    public void addExemplaire(Exemplaire exemplaire) { exemplaires.add(exemplaire); }

    public Livre trouverLivreParId(int id) {
        return livres.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    public Membre trouverMembreParId(int id) {
        return membres.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public Exemplaire trouverExemplaireParId(int id) {
        return exemplaires.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }

    public Exemplaire trouverExemplaireDisponible(String isbn) {
        return exemplaires.stream()
                .filter(e -> e.getIsbn().equals(isbn) && e.isDisponible())
                .findFirst().orElse(null);
    }

    public List<Emprunt> getEmpruntsMembre(int membreId) {
        return emprunts.stream()
                .filter(e -> e.getMembre().getId() == membreId && !e.isActif())
                .collect(Collectors.toList());
    }

    public List<Emprunt> getEmpruntsEnRetard() {
        return emprunts.stream()
                .filter(Emprunt::estEnRetard)
                .collect(Collectors.toList());
    }

    public List<Livre> rechercherLivres(String terme) {
        String lower = terme.toLowerCase();
        return livres.stream()
                .filter(l -> l.getTitre().toLowerCase().contains(lower) ||
                            l.getAuteur().toLowerCase().contains(lower) ||
                            l.getIsbn().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public boolean isbnExiste(String isbn) {
        return livres.stream().anyMatch(l -> l.getIsbn().equals(isbn));
    }
}
