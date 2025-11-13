
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestionCoursMain {
     Scanner sc = new Scanner(System.in);
     List<Etudiant> etudiants = new ArrayList<>();
     List<Instructeur> instructeurs = new ArrayList<>();
     List<Cours> coursList = new ArrayList<>();

    public  void main(String[] args) {
        int choix;
        do {
            System.out.println("\n=== Menu Gestion des Cours ===");
            System.out.println("1. Ajouter un étudiant");
            System.out.println("2. Ajouter un instructeur");
            System.out.println("3. Ajouter un cours");
            System.out.println("4. Inscrire un étudiant à un cours");
            System.out.println("5. Assigner un instructeur à un cours");
            System.out.println("6. Afficher les détails d’un cours");
            System.out.println("7. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1 : ajouterEtudiant();break;
                case 2 : ajouterInstructeur();break;
                case 3 : ajouterCours();break;
                case 4 : inscrireEtudiant();break;
                case 5 : assignerInstructeur();break;
                case 6 : afficherDetailsCours();break;
                case 7 : System.out.println(" Fin du programme !");break;
                default : System.out.println("Choix invalide !");
            }

        } while (choix != 7);
    }

    public void ajouterEtudiant() {
        System.out.print("ID étudiant : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Email : ");
        String email = sc.nextLine();
        etudiants.add(new Etudiant(id, nom, email));
        System.out.println(" etudiant ajouté !");
    }

    public void ajouterInstructeur() {
        System.out.print("ID instructeur : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Spécialisation : ");
        String spec = sc.nextLine();
        instructeurs.add(new Instructeur(id, nom, spec));
        System.out.println("Instructeur ajouté !");
    }

    public void ajouterCours() {
        System.out.print("ID cours : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Titre : ");
        String titre = sc.nextLine();
        System.out.print("Description : ");
        String desc = sc.nextLine();
        coursList.add(new Cours(id, titre, desc));
        System.out.println("Cours ajouté !");
    }

    public void inscrireEtudiant() {
        System.out.print("Entrez l’ID de l’étudiant : ");
        int idE = sc.nextInt();
        System.out.print("Entrez l’ID du cours : ");
        int idC = sc.nextInt();

        Etudiant e = trouverEtudiant(idE);
        Cours c = trouverCours(idC);

        if (e != null && c != null)
            e.inscrire(c);
        else
            System.out.println(" etudiant ou cours introuvable !");
    }

    public void assignerInstructeur() {
        System.out.print("Entrez l’ID du cours : ");
        int idC = sc.nextInt();
        System.out.print("Entrez l’ID de l’instructeur : ");
        int idI = sc.nextInt();

        Cours c = trouverCours(idC);
        Instructeur i = trouverInstructeur(idI);

        if (c != null && i != null)
            i.assignerCours(c);
        else
            System.out.println("️ Cours ou instructeur introuvable !");
    }

    public void afficherDetailsCours() {
        System.out.print("Entrez l’ID du cours : ");
        int idC = sc.nextInt();
        Cours c = trouverCours(idC);
        if (c != null)
            c.afficherDetails();
        else
            System.out.println(" Cours introuvable !");
    }

    // 🔍 Fonctions de recherche
     Etudiant trouverEtudiant(int id) {
        for (Etudiant e : etudiants)
            if (e.studentId == id)
                return e;
        return null;
    }

     Instructeur trouverInstructeur(int id) {
        for (Instructeur i : instructeurs)
            if (i.instructorId == id)
                return i;
        return null;
    }

     Cours trouverCours(int id) {
        for (Cours c : coursList)
            if (c.courseId == id)
                return c;
        return null;
    }
}
