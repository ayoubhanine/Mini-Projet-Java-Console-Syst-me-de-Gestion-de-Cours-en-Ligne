import java.util.ArrayList;
import java.util.List;

public class Instructeur {
    public int instructorId;
    public String nom;
    public String specialisation;
    public List<Cours> coursEnseignes;

    public Instructeur(int instructorId, String nom, String specialisation) {
        this.instructorId = instructorId;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursEnseignes = new ArrayList<>();
    }
    public void assignerCours(Cours c) {
        coursEnseignes.add(c);
        c.assignerInstructeur(this);
        System.out.println(" Cours '" + c.titre + "' assigné à l'instructeur " + nom);
    }
    public void afficherCours() {
        System.out.println("\n=== Cours enseignés par " + nom + " ===");
        if (coursEnseignes.isEmpty()) {
            System.out.println("Aucun cours assigné.");
        } else {
            for (Cours c : coursEnseignes) {
                System.out.println("- " + c.titre);
            }
        }
    }
}

