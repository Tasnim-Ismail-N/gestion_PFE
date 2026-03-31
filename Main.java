public class Main {
    public static void main(String[] args) {
        try {
            Etudiant etudiant1 = new Etudiant("E001", "Ons", "Licence", "Informatique", true, 5, 2, 3);
            etudiant1.getDossier().ajouterModule("Programmation Java", 16.5, 5);
            etudiant1.getDossier().ajouterModule("Base de données", 14.0, 4);
            double moyenne = etudiant1.getDossier().calculerMoyenneGenerale();
            System.out.println("Moyenne générale de " + etudiant1.getNom() + " : " + moyenne);

            boolean creditsValides = etudiant1.getDossier().sontCreditsValides(9);
            if (creditsValides) {
                System.out.println("Crédits validés pour accéder au projet.");
            } else {
                System.out.println("Crédits insuffisants pour accéder au projet.");
            }

            Entreprise entreprise1 = new Entreprise("TechCorp", 10);
            Stage stage1 = new Stage("S001", "Développement d'une app", entreprise1);
            etudiant1.getDossier().ajouterStagePrecedent(stage1);

            Encadrant encadrant1 = new Encadrant("E001", "Dr. Smith", 5);
            Projet projet1 = new Projet("P001", "Développement d'un logiciel de gestion", "Informatique");
            projet1.affecterEtudiant(etudiant1);
            projet1.assignerEncadrant(encadrant1);
            Encadrant encadrant2 = new Encadrant("E002", "Dr. Lemoine", 0);
            projet1.changerEncadrant(encadrant2);
            System.out.println("Encadrant après changement : " + projet1.getEncadrant().getNom());


            Rapport rapport1 = new Rapport("R001", etudiant1, "2024-06-15");
            etudiant1.getDossier().soumettreRapport(rapport1);
            rapport1.marquerCommeCorrige();
            System.out.println("Le rapport a été corrigé : " + rapport1.getDateSoumission());

            MembreJury membre1 = new MembreJury("J001", "Dr. Smith", "Informatique");
            MembreJury membre2 = new MembreJury("J002", "Pr. Lemoine", "Systèmes d'information");
            MembreJury membre3 = new MembreJury("J003", "Dr. Martin", "Développement logiciel");
            Salle salle1 = new Salle("Salle A", 30);

            Soutenance soutenance1 = new Soutenance(projet1, etudiant1);
            soutenance1.ajouterJury(membre1);
            soutenance1.ajouterJury(membre2);
            soutenance1.ajouterJury(membre3);
            soutenance1.planifierSoutenance("2024-06-15", salle1);
            soutenance1.attribuerNoteFinale(16.5);
            soutenance1.genererRapportEvaluation("Très bon projet, bien présenté, mais quelques améliorations possibles.");

            System.out.println("Soutenance prévue pour " + etudiant1.getNom());
            System.out.println("Date de soutenance : " + soutenance1.getDate());
            System.out.println("Salle : " + soutenance1.getSalle().getNom());
            System.out.println("Note finale : " + soutenance1.getNoteFinale());
            System.out.println("Rapport d'évaluation : " + soutenance1.getRapportEvaluation());

            String attestation = soutenance1.genererAttestationDeSoutenance();
            String procesVerbal = soutenance1.genererProcesVerbal();
            System.out.println("\nDocuments générés :");
            System.out.println("Attestation : \n" + attestation);
            System.out.println("Procès-verbal : \n" + procesVerbal);

            soutenance1.ajouterReclamation("Demande de révision de note.");
            soutenance1.ajouterReclamation("Prolongation du délai de remise du rapport.");
            System.out.println("\nRéclamations associées :");
            for (String reclamation : soutenance1.getReclamations()) {
                if (reclamation != null) {
                    System.out.println("- " + reclamation);
                }
            }

            Etudiant etudiant2 = new Etudiant("E002", "Ali", "Master", "Informatique", true, 4, 3, 3);
            etudiant2.getDossier().ajouterModule("Algorithmes avancés", 18.0, 6);
            etudiant2.getDossier().ajouterModule("Réseaux", 15.0, 5);
            double moyenne2 = etudiant2.getDossier().calculerMoyenneGenerale();
            System.out.println("\nMoyenne générale de " + etudiant2.getNom() + " : " + moyenne2);

            boolean creditsValides2 = etudiant2.getDossier().sontCreditsValides(11);
            if (creditsValides2) {
                System.out.println("Crédits validés pour accéder au projet.");
            } else {
                System.out.println("Crédits insuffisants pour accéder au projet.");
            }

            Entreprise entreprise2 = new Entreprise("InnoTech", 5);
            Stage stage2 = new Stage("S002", "Création d'une application mobile", entreprise2);
            etudiant2.getDossier().ajouterStagePrecedent(stage2);

            Projet projet2 = new Projet("P002", "Développement d'une application mobile", "Informatique");
            projet2.affecterEtudiant(etudiant2);
            if(encadrant2.estDisponible()){
            projet2.assignerEncadrant(encadrant2);}

            Rapport rapport2 = new Rapport("R002", etudiant2, "2024-07-20");
            etudiant2.getDossier().soumettreRapport(rapport2);
            rapport2.marquerCommeCorrige();
            System.out.println("Le rapport a été corrigé : " + rapport2.getDateSoumission());

            Soutenance soutenance2 = new Soutenance(projet2, etudiant2);
            soutenance2.ajouterJury(membre1);
            soutenance2.ajouterJury(membre2);
            soutenance2.ajouterJury(membre3);
            soutenance2.planifierSoutenance("2024-07-20", salle1);
            soutenance2.attribuerNoteFinale(17.0);
            soutenance2.genererRapportEvaluation("Excellente présentation et application fonctionnelle.");

            System.out.println("\nSoutenance prévue pour " + etudiant2.getNom());
            System.out.println("Date de soutenance : " + soutenance2.getDate());
            System.out.println("Salle : " + soutenance2.getSalle().getNom());
            System.out.println("Note finale : " + soutenance2.getNoteFinale());
            System.out.println("Rapport d'évaluation : " + soutenance2.getRapportEvaluation());

            String attestation2 = soutenance2.genererAttestationDeSoutenance();
            String procesVerbal2 = soutenance2.genererProcesVerbal();
            System.out.println("\nDocuments générés pour " + etudiant2.getNom() + " :");
            System.out.println("Attestation : \n" + attestation2);
            System.out.println("Procès-verbal : \n" + procesVerbal2);

            soutenance2.ajouterReclamation("Demande de révision de note.");
            soutenance2.ajouterReclamation("Demande d'amélioration de la présentation.");
            System.out.println("\nRéclamations associées pour " + etudiant2.getNom() + " :");
            for (String reclamation : soutenance2.getReclamations()) {
                if (reclamation != null) {
                    System.out.println("- " + reclamation);
                }
            }
            TableauDeBord tableauDeBord = new TableauDeBord();
            tableauDeBord.ajouterStage(stage1);
            tableauDeBord.ajouterProjet(projet1);
            tableauDeBord.ajouterSoutenance(soutenance1);

            tableauDeBord.afficherTableauDeBord();

        } catch (GestionException e) {
            System.err.println("Erreur : " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erreur générale : " + e.getMessage());
        }
    }
}
