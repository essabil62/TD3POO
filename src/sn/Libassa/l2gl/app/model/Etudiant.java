package sn.Libassa.l2gl.app.model;

import java.util.Objects;

public final class Etudiant extends Personne implements  Affichable{

        private final String matricule;

        public Etudiant(String nom, String email, String matricule) {
            super(nom, email);

            if (matricule == null || matricule.isBlank()){
                throw new IllegalArgumentException("Matricule invalide");
            }
            if (!matricule.matches("\\d{4}-\\d{3}")) {
                throw new IllegalArgumentException("Format matricule invalide");
            }
            this.matricule = matricule;
        }

        public String getMatricule() {
            return matricule;
        }

        @Override
        public String role() {
            return Etudiant.class.getName(); //retourne le nom de la classe
        }
        @Override
        public String identite(){
            return super.identite() + ",Matricule : "+matricule;

        }

    public String identite(String prefixe){
        return prefixe + identite();

    }
    public String afficher(){
            return "Etudiant :" + matricule +"--" +getNom();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)return  true;
        if (!(o instanceof Etudiant etudiant)) return false;
        return Objects.equals(matricule, etudiant.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }
}
