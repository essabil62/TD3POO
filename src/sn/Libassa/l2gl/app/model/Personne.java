package sn.Libassa.l2gl.app.model;

public abstract class Personne {
    protected final String nom;
    protected final String email;


    public Personne (String nom ,String email){

        if (nom==null  || nom.isBlank()){
            throw new IllegalArgumentException("Nom invalide");
        }
        if (email==null  || email.isBlank()){
            throw new IllegalArgumentException("Email invalide");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email invalide : doit contenir @");
        }

        this.nom=nom;
        this.email=email;
    }
    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String identite(){
        return "Nom : "+ nom + " ,Email : " + email;
    }

    public abstract String role();


    public final String carte() {

        StringBuilder sb = new StringBuilder();

        sb.append("ROLE: ").append(role()).append("\n");
        sb.append("IDENTITE: ").append(identite()).append("\n");
        sb.append("CONTACT: ").append(getEmail());

        return sb.toString();
    }

}
