package sn.Libassa.l2gl.app.model;

import java.util.Objects;

public class Module implements Affichable {
    private final String code;
    private final String libelle;

    public Module(String code, String libelle) {

        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Code invalide");
        }

        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Libellé invalide");
        }

        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String afficher() {
        return "Module : " + code + " - " + libelle;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (!(o instanceof Module module)) return false;
        return Objects.equals(code, module.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
