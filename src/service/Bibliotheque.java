package service;

import db.Database;
import model.*;
import java.util.List;

public class Bibliotheque {
    private Database db;
    
    public Bibliotheque() {
        this.db = Database.getInstance();
    }
    
    public void afficherLivres() {
        System.out.println("\n=== LISTE DES LIVRES ===");
        
        List<Livre> livres = db.getLivres();
        
        if (livres.isEmpty()) {
            System.out.println("Aucun livre.");
            return;
        }
        
        System.out.printf("%-4s | %-25s | %-20s | %-10s | %-6s%n", "ID", "Titre", "Auteur", "Genre", "Dispo");
        System.out.println("------|---------------------------|----------------------|------------|---------");
        
        for (Livre livre : livres) {
            int dispo = livre.getNbExemplairesDisponibles();
            int total = livre.getNbExemplairesTotal();
            String etat = dispo > 0 ? dispo + "/" + total : "INDISPO";
            System.out.printf("%-4d | %-25s | %-20s | %-10s | %-6s%n",
                    livre.getId(), 
                    tronquer(livre.getTitre(), 25), 
                    tronquer(livre.getAuteur(), 20), 
                    livre.getGenre(), 
                    etat);
        }
        
        System.out.println("\nTotal: " + livres.size() + " livre(s)");
    }
    
    public void afficherMembres() {
        System.out.println("\n=== LISTE DES MEMBRES ===");
        
        List<Membre> membres = db.getMembres();
        
        if (membres.isEmpty()) {
            System.out.println("Aucun membre.");
            return;
        }
        
        System.out.printf("%-4s | %-15s | %-25s | %-12s | %-4s%n", "ID", "Nom", "Email", "Telephone", "Emp.");
        System.out.println("------|-----------------|-------------------------|--------------|------");
        
        for (Membre membre : membres) {
            System.out.printf("%-4d | %-15s | %-25s | %-12s | %-4d%n",
                    membre.getId(), 
                    tronquer(membre.getNomComplet(), 15), 
                    membre.getEmail(), 
                    membre.getTelephone(), 
                    membre.getEmpruntsActifs());
        }
        
        System.out.println("\nTotal: " + membres.size() + " membre(s)");
    }
    
    public void afficherEmprunts() {
        System.out.println("\n=== LISTE DES EMPRUNTS ===");
        
        List<Emprunt> emprunts = db.getEmprunts();
        
        if (emprunts.isEmpty()) {
            System.out.println("Aucun emprunt.");
            return;
        }
        
        System.out.printf("%-4s | %-15s | %-10s | %-10s | %-12s%n", "ID", "Membre", "ISBN", "Statut", "Retour Prevu");
        System.out.println("------|-----------------|-----------|------------|--------------");
        
        for (Emprunt emp : emprunts) {
            String statut = emp.isActif() ? (emp.estEnRetard() ? "RETARD" : "En cours") : "Retourne";
            System.out.printf("%-4d | %-15s | %-10s | %-10s | %-12s%n",
                    emp.getId(), 
                    tronquer(emp.getMembre().getNomComplet(), 15), 
                    emp.getExemplaire().getIsbn(), 
                    statut,
                    emp.getDateRetourPrevue().toString());
        }
        
        long actifs = emprunts.stream().filter(Emprunt::isActif).count();
        long retours = emprunts.stream().filter(e -> !e.isActif()).count();
        System.out.println("\nEn cours: " + actifs + " | Retournes: " + retours);
    }
    
    public void ajouterLivre(String isbn, String titre, String auteur, String editeur,
                            int annee, String genre, int nbPages, int nbExemplaires) {
        if (db.isbnExiste(isbn)) {
            System.out.println("Erreur: Un livre avec cet ISBN existe deja.");
            return;
        }
        Livre livre = new Livre(db.getNextIdLivre(), isbn, titre, auteur, editeur, annee, genre, nbPages);
        for (int i = 0; i < nbExemplaires; i++) {
            Exemplaire ex = new Exemplaire(db.getNextIdExemplaire(), isbn, "Rayon automatique");
            livre.addExemplaire(ex);
            db.addExemplaire(ex);
        }
        db.addLivre(livre);
        System.out.println("Livre ajoute avec succes!");
    }
    
    public void ajouterMembre(String nom, String prenom, String email, String telephone) {
        Membre membre = new Membre(db.getNextIdMembre(), nom, prenom, email, telephone);
        db.addMembre(membre);
        System.out.println("Membre inscrit avec succes!");
    }
    
    public boolean effectuerEmprunt(int membreId, int exemplaireId) {
        Membre membre = db.trouverMembreParId(membreId);
        Exemplaire exemplaire = db.trouverExemplaireParId(exemplaireId);

        if (membre == null) {
            System.out.println("Erreur: Membre non trouve.");
            return false;
        }
        if (exemplaire == null) {
            System.out.println("Erreur: Exemplaire non trouve.");
            return false;
        }
        if (!exemplaire.isDisponible()) {
            System.out.println("Erreur: Exemplaire non disponible.");
            return false;
        }
        if (membre.getEmpruntsActifs() >= 3) {
            System.out.println("Erreur: Le membre a atteint le maximum de 3 emprunts.");
            return false;
        }
        if (membre.getEmpruntsEnRetard() > 0) {
            System.out.println("Erreur: Le membre a des emprunts en retard.");
            return false;
        }

        Emprunt emprunt = new Emprunt(db.getNextIdEmprunt(), membre, exemplaire);
        exemplaire.setDisponible(false);
        membre.addEmprunt(emprunt);
        db.addEmprunt(emprunt);
        
        System.out.println("Emprunt effectue!");
        System.out.println("ID emprunt: " + emprunt.getId());
        System.out.println("Retour prevu: " + emprunt.getDateRetourPrevue());
        return true;
    }
    
    public boolean retournerExemplaire(int empruntId) {
        List<Emprunt> emprunts = db.getEmprunts();
        Emprunt emprunt = emprunts.stream()
                .filter(e -> e.getId() == empruntId && e.isActif())
                .findFirst().orElse(null);

        if (emprunt == null) {
            System.out.println("Erreur: Emprunt non trouve.");
            return false;
        }

        emprunt.retourner();
        if (emprunt.estEnRetard()) {
            double montant = emprunt.getJoursRetard() * db.getCaisse().getAmendeParJour();
            db.getCaisse().ajouterAmende(montant);
            System.out.println("Livre retourne avec " + emprunt.getJoursRetard() + " jours de retard!");
            System.out.println("Amende: " + String.format("%.2f EUR", montant));
        } else {
            System.out.println("Livre retourne avec succes!");
        }
        return true;
    }
    
    public void rechercher(String terme) {
        System.out.println("\n=== RESULTATS POUR \"" + terme + "\" ===");
        
        List<Livre> resultats = db.rechercherLivres(terme);
        
        if (resultats.isEmpty()) {
            System.out.println("Aucun resultat.");
            return;
        }
        
        System.out.printf("%-4s | %-25s | %-20s | %-6s%n", "ID", "Titre", "Auteur", "Dispo");
        System.out.println("------|---------------------------|----------------------|---------");
        
        for (Livre livre : resultats) {
            int dispo = livre.getNbExemplairesDisponibles();
            int total = livre.getNbExemplairesTotal();
            System.out.printf("%-4d | %-25s | %-20s | %-6s%n",
                    livre.getId(), 
                    tronquer(livre.getTitre(), 25), 
                    tronquer(livre.getAuteur(), 20), 
                    dispo + "/" + total);
        }
        
        System.out.println("\n" + resultats.size() + " resultat(s)");
    }
    
    public void afficherStatistiques() {
        System.out.println("\n=== STATISTIQUES ===");
        
        int totalLivres = db.getLivres().size();
        int totalEx = db.getExemplaires().size();
        int dispoEx = (int) db.getExemplaires().stream().filter(model.Exemplaire::isDisponible).count();
        int totalMembres = db.getMembres().size();
        int empruntsCours = (int) db.getEmprunts().stream().filter(Emprunt::isActif).count();
        int retours = (int) db.getEmprunts().stream().filter(e -> !e.isActif()).count();
        int retards = db.getEmpruntsEnRetard().size();
        
        System.out.println("\nCollection:");
        System.out.println("  Total livres: " + totalLivres);
        System.out.println("  Total exemplaires: " + totalEx);
        System.out.println("  Disponibles: " + dispoEx);
        System.out.println("  Total membres: " + totalMembres);
        
        System.out.println("\nEmprunts:");
        System.out.println("  En cours: " + empruntsCours);
        System.out.println("  Retournes: " + retours);
        System.out.println("  En retard: " + retards);
        
        System.out.println("\nCaisse:");
        System.out.println("  Solde: " + String.format("%.2f EUR", db.getCaisse().getSolde()));
        System.out.println("  Amendes: " + String.format("%.2f EUR", db.getCaisse().getMontantAmendes()));
    }
    
    public void afficherEmpruntsEnRetard() {
        System.out.println("\n=== EMPRUNTS EN RETARD ===");
        
        List<Emprunt> retards = db.getEmpruntsEnRetard();
        
        if (retards.isEmpty()) {
            System.out.println("Aucun emprunt en retard.");
            return;
        }
        
        System.out.printf("%-4s | %-15s | %-10s | %-6s | %-10s%n", "ID", "Membre", "ISBN", "Jours", "Amende");
        System.out.println("------|-----------------|-----------|--------|------------");
        
        double totalAmendes = 0;
        
        for (Emprunt emp : retards) {
            double montant = emp.getJoursRetard() * db.getCaisse().getAmendeParJour();
            totalAmendes += montant;
            
            System.out.printf("%-4d | %-15s | %-10s | %-6d | %-10.2f EUR%n",
                    emp.getId(), 
                    tronquer(emp.getMembre().getNomComplet(), 15), 
                    emp.getExemplaire().getIsbn(), 
                    emp.getJoursRetard(),
                    montant);
        }
        
        System.out.println("\nTotal amendes: " + String.format("%.2f EUR", totalAmendes));
        System.out.println(retards.size() + " emprunt(s) en retard.");
    }
    
    private String tronquer(String str, int max) {
        if (str == null) return "";
        if (str.length() <= max) return str;
        return str.substring(0, max - 3) + "...";
    }
}
