public class Etudiant {
    private String id;
    private String nom;
    private String parcours;
    private String specialite;
    private boolean prerequisValides;
    private DossierAcademique dossier;

    public Etudiant(String id, String nom, String parcours, String specialite, boolean prerequisValides, int capaciteModules, int capaciteStages, int capaciteRapports) {
        this.id = id;
        this.nom = nom;
        this.parcours = parcours;
        this.specialite = specialite;
        this.prerequisValides = prerequisValides;
        this.dossier = new DossierAcademique(capaciteModules, capaciteStages, capaciteRapports);
    }

    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public boolean sontPrerequisValides() {
        return prerequisValides;
    }

    public DossierAcademique getDossier() {
        return dossier;
    }
}
