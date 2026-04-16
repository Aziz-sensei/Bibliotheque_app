package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Membre {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private LocalDate dateInscription;
    private List<Emprunt> emprunts;

    public Membre(int id, String nom, String prenom, String email, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.dateInscription = LocalDate.now();
        this.emprunts = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public LocalDate getDateInscription() { return dateInscription; }
    public List<Emprunt> getEmprunts() { return emprunts; }

    public void addEmprunt(Emprunt emprunt) { emprunts.add(emprunt); }

    public int getEmpruntsActifs() {
        return (int) emprunts.stream().filter(e -> !e.isRetourn()).count();
    }

    public int getEmpruntsEnRetard() {
        return (int) emprunts.stream().filter(Emprunt::estEnRetard).count();
    }

    public String getNomComplet() { return prenom + " " + nom; }

    @Override
    public String toString() {
        return "Membre{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
