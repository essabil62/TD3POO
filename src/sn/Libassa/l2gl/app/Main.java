package sn.Libassa.l2gl.app;

import sn.Libassa.l2gl.app.model.Etudiant;
import sn.Libassa.l2gl.app.model.Personne;
import sn.Libassa.l2gl.app.model.Affichable;
import sn.Libassa.l2gl.app.model.Module;
import sn.Libassa.l2gl.app.model.Note;
import sn.Libassa.l2gl.app.model.Duo;
import sn.Libassa.l2gl.app.model.TableauxUtils;

public class Main {
    public static void main(String[] args) {
        Personne p = new Etudiant("Libasse", "libasse62@gmail.com", "2022-001");
        System.out.println(p.identite());

        Affichable[] elements = {
                new Etudiant("mai", "mai@gmail.com", "2023-001"),
                new Module("ALGO", "Algorithmique")
        };

        for (Affichable e : elements) {
            System.out.println(e.afficher());
        }

        Etudiant e1 = new Etudiant("Tafsir", "tafsir@gmail.com", "2024-001");
        Module m1 = new Module("ALGO", "Algorithmique");

        Note n1 = new Note(e1, m1, 8);
        Note n2 = new Note(e1, m1, 12);
        Note n3 = new Note(e1, m1, 17);

        System.out.println("Note 1 : " + n1.getValeur() + " - " + n1.mention());
        System.out.println("Note 2 : " + n2.getValeur() + " - " + n2.mention());
        System.out.println("Note 3 : " + n3.getValeur() + " - " + n3.mention());

        // Pour teste Q6
        Etudiant e3 = new Etudiant("Libassa", "libassa@gmail.com", "2024-001");
        Etudiant e4 = new Etudiant("Libassa", "libassa@gmail.com", "2024-001");

        System.out.println("Même identite (Etudiant) : " + e3.equals(e4));
        System.out.println("Même objet (==) : " + (e3 == e3));

        Module m3 = new Module("ALGO", "Algorithmique");
        Module m4 = new Module("ALGO", "Algo avance");

        System.out.println("Même identite (Module) : " + m3.equals(m4));

        Note n4 = new Note(e3, m3, 10);
        Note n5 = new Note(e4, m4, 18);

        System.out.println("Notes differentes mais meme identite : " + n4.equals(n5));

        // teste pour Q7
        Etudiant e = new Etudiant("Libasse","libasse62@gmail.com","2022-001");

        System.out.println(e.carte());

        // test pour duo
        Module md = new Module("MATH", "Mathematique");
        Etudiant et= new Etudiant("papa", "papa@gmail.com", "2004-001");

        Duo<Module, Double> noteModule = new Duo<>(md, 15.5);
        System.out.println(noteModule);

        Duo<String, Etudiant> cleEtudiant = new Duo<>("clé1", e);
        System.out.println(cleEtudiant);

        Duo<Etudiant, String> test1 = new Duo<>(e, "clé");
        Duo<String, Etudiant> test2 = new Duo<>("clé", e);

        System.out.println("test1 : " + test1);
        System.out.println("test2 : " + test2);
        // Test pour TableauxUtils

        Etudiant[] etudiants = {
                new Etudiant("Coumba", "coumba@gmail.com", "2006-001"),
                new Etudiant("Rane", "rane@gmail.com", "2001-002")
        };

        Etudiant cibleEtudiant = new Etudiant("Coumba", "coumba@gmail.com", "2006-001");

        System.out.println("Index Etudiant : " +
                TableauxUtils.indexOf(etudiants, cibleEtudiant));


// Test avec Module
        Module[] modules = {
                new Module("ALGO", "Algorithmique"),
                new Module("POO", "Programmation Orientee Objet")
        };

        Module cibleModule = new Module("POO", "Programmation Orientee Objet");

        System.out.println("Index Module : " +
                TableauxUtils.indexOf(modules, cibleModule));


// Test avec String
        String[] mots = {"Java", "Python", "C++"};

        System.out.println("Index String : " +
                TableauxUtils.indexOf(mots, "Python"));
    }

}