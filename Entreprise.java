public class Entreprise {
    private String nom;
    private Stage[] offresDeStage;
    private int indexOffre = 0;

    public Entreprise(String nom, int capacite) {
        this.nom = nom;
        this.offresDeStage = new Stage[capacite]; // Capacité du tableau
    }

    public void ajouterStage(Stage stage) {
        if (indexOffre < offresDeStage.length) {
            offresDeStage[indexOffre] = stage;
            indexOffre++;
        } else {
            System.err.println("Erreur : La capacité maximale des offres de stage est atteinte !");
        }
    }

    public Stage[] getOffresDeStage() {
        return offresDeStage;
    }

    public String getNom() {
        return nom;
    }
}
