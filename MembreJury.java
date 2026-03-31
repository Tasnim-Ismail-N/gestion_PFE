public class MembreJury {
    private String id;
    private String nom;
    private String specialite;

    public MembreJury(String id, String nom, String specialite) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
    }

    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }
}
