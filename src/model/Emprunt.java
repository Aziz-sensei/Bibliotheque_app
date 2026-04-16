package model;

import java.time.LocalDate;

public class Emprunt {
    private int id;
    private Membre membre;
    private Exemplaire exemplaire;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourReelle;
    private boolean retourne;

    public Emprunt(int id, Membre membre, Exemplaire exemplaire) {
        this.id = id;
        this.membre = membre;
        this.exemplaire = exemplaire;
        this.dateEmprunt = LocalDate.now();
        this.dateRetourPrevue = LocalDate.now().plusDays(14);
        this.retourne = false;
    }

    public int getId() { return id; }
    public Membre getMembre() { return membre; }
    public Exemplaire getExemplaire() { return exemplaire; }
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }
    public LocalDate getDateRetourReelle() { return dateRetourReelle; }
    public boolean isRetourn() { return retourne; }

    public void retourner() {
        this.dateRetourReelle = LocalDate.now();
        this.retourne = true;
        this.exemplaire.setDisponible(true);
    }

    public boolean estEnRetard() {
        if (retourne) return false;
        return LocalDate.now().isAfter(dateRetourPrevue);
    }

    public boolean isActif() { return !retourne; }

    public long getJoursRetard() {
        if (!estEnRetard()) return 0;
        return java.time.temporal.ChronoUnit.DAYS.between(dateRetourPrevue, LocalDate.now());
    }
}
