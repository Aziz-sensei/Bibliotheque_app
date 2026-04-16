import service.Bibliotheque;
import java.util.Scanner;

public class Main {
    private static Bibliotheque bibliotheque = new Bibliotheque();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("\n=== BIBLIOTHEQUE ===\n");
        
        boolean running = true;
        while (running) {
            afficherMenu();
            System.out.print("Choix: ");
            int choix = lireEntier();
            
            switch (choix) {
                case 1: bibliotheque.afficherLivres(); break;
                case 2: bibliotheque.afficherMembres(); break;
                case 3: bibliotheque.afficherEmprunts(); break;
                case 4: ajouterLivre(); break;
                case 5: ajouterMembre(); break;
                case 6: effectuerEmprunt(); break;
                case 7: retournerExemplaire(); break;
                case 8: rechercher(); break;
                case 9: bibliotheque.afficherStatistiques(); break;
                case 10: bibliotheque.afficherEmpruntsEnRetard(); break;
                case 0: running = false; break;
            }
            
            if (running && choix != 0) {
                System.out.print("\nAppuyez sur Entree...");
                scanner.nextLine();
            }
        }
        
        System.out.println("\nAu revoir!\n");
        scanner.close();
    }
    
    private static void afficherMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Afficher les livres");
        System.out.println("2. Afficher les membres");
        System.out.println("3. Afficher les emprunts");
        System.out.println("4. Ajouter un livre");
        System.out.println("5. Inscrire un membre");
        System.out.println("6. Effectuer un emprunt");
        System.out.println("7. Retourner un livre");
        System.out.println("8. Rechercher");
        System.out.println("9. Statistiques");
        System.out.println("10. Emprunts en retard");
        System.out.println("0. Quitter");
    }
    
    private static void ajouterLivre() {
        System.out.println("\n--- AJOUTER UN LIVRE ---");
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Titre: ");
        String titre = scanner.nextLine();
        System.out.print("Auteur: ");
        String auteur = scanner.nextLine();
        System.out.print("Editeur: ");
        String editeur = scanner.nextLine();
        System.out.print("Annee: ");
        int annee = lireEntier();
        System.out.print("Genre: ");
        String genre = scanner.nextLine();
        System.out.print("Nombre de pages: ");
        int nbPages = lireEntier();
        System.out.print("Nombre d'exemplaires: ");
        int nbEx = lireEntier();
        
        bibliotheque.ajouterLivre(isbn, titre, auteur, editeur, annee, genre, nbPages, nbEx);
    }
    
    private static void ajouterMembre() {
        System.out.println("\n--- INSCRIRE UN MEMBRE ---");
        System.out.print("Nom: ");
        String nom = scanner.nextLine();
        System.out.print("Prenom: ");
        String prenom = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Telephone: ");
        String tel = scanner.nextLine();
        
        bibliotheque.ajouterMembre(nom, prenom, email, tel);
    }
    
    private static void effectuerEmprunt() {
        System.out.println("\n--- EFFECTUER UN EMPRUNT ---");
        System.out.print("ID du membre: ");
        int membreId = lireEntier();
        System.out.print("ID de l'exemplaire: ");
        int exemplaireId = lireEntier();
        
        bibliotheque.effectuerEmprunt(membreId, exemplaireId);
    }
    
    private static void retournerExemplaire() {
        System.out.println("\n--- RETOURNER UN LIVRE ---");
        System.out.print("ID de l'emprunt: ");
        int empruntId = lireEntier();
        
        bibliotheque.retournerExemplaire(empruntId);
    }
    
    private static void rechercher() {
        System.out.println("\n--- RECHERCHER ---");
        System.out.print("Terme de recherche: ");
        String terme = scanner.nextLine();
        
        bibliotheque.rechercher(terme);
    }
    
    private static int lireEntier() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("Invalide. Reessayez: ");
            }
        }
    }
}
