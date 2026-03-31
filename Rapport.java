public class Rapport {
    private String id;
    private Etudiant etudiant;
    private String dateSoumission;
    private boolean estCorrige;

    public Rapport(String id, Etudiant etudiant, String dateSoumission) {
        this.id = id;
        this.etudiant = etudiant;
        this.dateSoumission = dateSoumission;
        this.estCorrige = false;
    }

    public void marquerCommeCorrige() {
        this.estCorrige = true;
    }

    public String getDateSoumission() {
        return dateSoumission;
    }
}
