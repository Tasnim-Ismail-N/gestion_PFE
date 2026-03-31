public class Soutenance {
    private Projet projet;
    private Etudiant etudiant;
    private String date;
    private Salle salle;
    private MembreJury[] jury;
    private int juryCount;
    private double noteFinale;
    private String rapportEvaluation;
    private String[] reclamations;

    public Soutenance(Projet projet, Etudiant etudiant) {
        this.projet = projet;
        this.etudiant = etudiant;
        this.jury = new MembreJury[3];
        this.juryCount = 0;
        this.reclamations = new String[5];
    }

    public void ajouterJury(MembreJury membre) throws GestionException {
        if (juryCount < jury.length) {
            jury[juryCount] = membre;
            juryCount++;
        } else {
            throw new GestionException("Le jury ne peut pas avoir plus de 3 membres.");
        }
    }

    public void planifierSoutenance(String date, Salle salle) {
        this.date = date;
        this.salle = salle;
    }


    public void attribuerNoteFinale(double note) {
        this.noteFinale = note;
    }

    public void genererRapportEvaluation(String rapport) {
        this.rapportEvaluation = rapport;
    }

    public String genererProcesVerbal() {
        return "Procès-Verbal de Soutenance :\n" +
                "Date : " + date + "\n" +
                "Salle : " + salle.getNom() + "\n" +
                "Étudiant : " + etudiant.getNom() + "\n" +
                "Projet : " + projet.getTitre() + "\n" +
                "Note Finale : " + noteFinale + "\n" +
                "Évaluation : " + rapportEvaluation;
    }

    public String genererAttestationDeSoutenance() {
        return "Attestation de Soutenance\n" +
                "Certifie que l'étudiant " + etudiant.getNom() + " a soutenu le projet : " + projet.getTitre() + "\n" +
                "Date : " + date + "\n" +
                "Note Finale : " + noteFinale;
    }

    public void ajouterReclamation(String reclamation) {
        for (int i = 0; i < reclamations.length; i++) {
            if (reclamations[i] == null) {
                reclamations[i] = reclamation;
                break;
            }
        }
    }

    public String[] getReclamations() {
        return reclamations;
    }

    public String getRapportEvaluation() {
        return rapportEvaluation;
    }

    public double getNoteFinale() {
        return noteFinale;
    }

    public String getDate() {
        return date;
    }

    public Salle getSalle() {
        return salle;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public MembreJury[] getJury() {
        return jury;
    }
}
