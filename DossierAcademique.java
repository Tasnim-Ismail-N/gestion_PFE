public class DossierAcademique {
    private String[] modulesSuivis;
    private double[] notesObtenues;
    private int[] creditsModules;
    private int indexModule = 0;

    private Stage[] stagesPrecedents;
    private int indexStage = 0;

    private Rapport[] rapportsSoumis;
    private int indexRapport = 0;

    public DossierAcademique(int capaciteModules, int capaciteStages, int capaciteRapports) {
        this.modulesSuivis = new String[capaciteModules];
        this.notesObtenues = new double[capaciteModules];
        this.creditsModules = new int[capaciteModules];
        this.stagesPrecedents = new Stage[capaciteStages];
        this.rapportsSoumis = new Rapport[capaciteRapports];
    }
    public void ajouterModule(String module, double note, int credits) throws GestionException {
        if (indexModule < modulesSuivis.length) {
            modulesSuivis[indexModule] = module;
            notesObtenues[indexModule] = note;
            creditsModules[indexModule] = credits;
            indexModule++;
        } else {
            throw new GestionException("Erreur : Capacité maximale des modules atteinte.");
        }
    }
    public void ajouterStagePrecedent(Stage stage) throws GestionException {
        if (indexStage < stagesPrecedents.length) {
            stagesPrecedents[indexStage] = stage;
            indexStage++;
        } else {
            throw new GestionException("Erreur : Capacité maximale des stages précédents atteinte.");
        }
    }
    public void soumettreRapport(Rapport rapport) throws GestionException {
        if (indexRapport < rapportsSoumis.length) {
            rapportsSoumis[indexRapport] = rapport;
            indexRapport++;
            System.out.println("Rapport soumis : " + rapport.getDateSoumission());
        } else {
            throw new GestionException("Erreur : Capacité maximale des rapports soumises atteinte.");
        }
    }

    public double calculerMoyenneGenerale() {
        if (indexModule == 0) return 0.0;
        double somme = 0;
        for (int i = 0; i < indexModule; i++) {
            somme += notesObtenues[i];
        }
        return somme / indexModule;
    }

    public boolean sontCreditsValides(int seuil) {
        int totalCredits = 0;
        for (int i = 0; i < indexModule; i++) {
            totalCredits += creditsModules[i];
        }
        return totalCredits >= seuil;
    }
}
