import java.util.ArrayList;
import java.util.List;

public class Cours {
    public int courseId;
    public String titre;
    public String description;
    public Instructeur instructeur;
    public List<Etudiant> etudiants;

    public Cours(int courseId, String titre, String description) {
        this.courseId = courseId;
        this.titre = titre;
        this.description = description;
        this.etudiants = new ArrayList<>();
    }
    public void ajouterEtudiant(Etudiant e) {
        etudiants.add(e);
    }
    public void assignerInstructeur(Instructeur i) {
        this.instructeur = i;
    }

    // Afficher les détails du cours
    public void afficherDetails() {
        System.out.println("\n=== Détails du cours ===");
        System.out.println("ID : " + courseId);
        System.out.println("Titre : " + titre);
        System.out.println("Description : " + description);

        if (instructeur != null)
            System.out.println("Instructeur : " + instructeur.nom + " " + instructeur.specialisation + " ");
        else
            System.out.println("Instructeur : non assigné");

        System.out.println("\nÉtudiants inscrits :");
        if (etudiants.isEmpty())
            System.out.println("Aucun étudiant inscrit.");
        else
            for (Etudiant e : etudiants)
                System.out.println("- " + e.nom + " " + e.email + " ");
    }
}
