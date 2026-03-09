package sn.Libassa.l2gl.app.model;

import java.util.Objects;

public class Note {
    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {

        if (etudiant == null) {
            throw new IllegalArgumentException("Etudiant null interdit");
        }

        if (module == null) {
            throw new IllegalArgumentException("Module null interdit");
        }

        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit ere entre 0 et 20");
        }

        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {

        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit etre entre 0 et 20");
        }

        this.valeur = valeur;
    }

    public boolean estValidee() {
        return valeur >= 10;
    }

    public String mention() {

        if (valeur < 10) {
            return "Ajourné";
        }
        else if (valeur <= 12) {
            return "Passable";
        }
        else if (valeur <= 14) {
            return "Assez bien";
        }
        else if (valeur <=16) {
            return "Bien";
        }
        else {
            return "Tres bien";
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)return true;
        if (o == null || getClass() != o.getClass()) return false;
        Note note = (Note) o;
        return Objects.equals(etudiant, note.etudiant) && Objects.equals(module, note.module);
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiant, module);
    }
}
