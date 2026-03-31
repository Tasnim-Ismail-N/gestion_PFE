import java.util.ArrayList;

public class TableauDeBord {
    private ArrayList<Stage> stages;
    private ArrayList<Projet> projets;
    private ArrayList<Soutenance> soutenances;

    public TableauDeBord() {
        stages = new ArrayList<>();
        projets = new ArrayList<>();
        soutenances = new ArrayList<>();
    }

    public void ajouterStage(Stage stage) {
        stages.add(stage);
    }

    public void ajouterProjet(Projet projet) {
        projets.add(projet);
    }

    public void ajouterSoutenance(Soutenance soutenance) {
        soutenances.add(soutenance);
    }

    public void afficherTableauDeBord() {
        System.out.println("Tableau de bord :\n");

        System.out.println("Stages :");
        for (Stage stage : stages) {
            System.out.println("- " + stage.getDescription());
        }

        System.out.println("\nProjets :");
        for (Projet projet : projets) {
            System.out.println("- " + projet.getTitre());
        }

        System.out.println("\nSoutenances :");
        for (Soutenance soutenance : soutenances) {
            System.out.println("- Soutenance pour l'étudiant " + soutenance.getEtudiant().getNom() + " prévue pour le " + soutenance.getDate());
        }
    }
}
