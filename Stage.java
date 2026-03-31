public class Stage {
    private String id;
    private String description;
    private Etudiant etudiantAffecte;
    private Entreprise entreprise;

    public Stage(String id, String description, Entreprise entreprise) {
        this.id = id;
        this.description = description;
        this.entreprise = entreprise;
    }

    public void affecterEtudiant(Etudiant etudiant) throws Exception {
        if (etudiant.sontPrerequisValides()) {
            this.etudiantAffecte = etudiant;
        } else {
            throw new Exception("Erreur : L'étudiant ne remplit pas les conditions pour ce stage !");
        }
    }

    public String getDescription() {
        return description;
    }
}
