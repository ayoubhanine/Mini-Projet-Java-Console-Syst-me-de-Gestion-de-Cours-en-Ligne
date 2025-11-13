import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    public int studentId;
    public String nom;
    public String email;
    public List<Cours> coursInscrits;

    public Etudiant(int studentId, String nom, String email) {
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
        this.coursInscrits = new ArrayList<>();
    }
    public void inscrire(Cours c) {
        coursInscrits.add(c);
        c.ajouterEtudiant(this);
        System.out.println("Étudiant " + nom + " inscrit au cours : " + c.titre);
    }
    public void afficherCours() {
        System.out.println("\n=== Cours de " + nom + " ===");
        if (coursInscrits.isEmpty()) {
            System.out.println("Aucun cours inscrit.");
        } else {
            for (Cours c : coursInscrits) {
                System.out.println("- " + c.titre);
            }
        }
    }


}


