public class Encadrant {
    private String id;
    private String nom;
    private int chargeMax;
    private int chargeActuelle;

    public Encadrant(String id, String nom, int chargeMax) {
        this.id = id;
        this.nom = nom;
        this.chargeMax = chargeMax;
        this.chargeActuelle = 0;
    }

    public boolean estDisponible() {
        return chargeActuelle < chargeMax;
    }

    public void augmenterCharge() throws GestionException {
        if (estDisponible()) {
            chargeActuelle++;
        } else {
            throw new GestionException("Erreur : L'encadrant " + nom + " a atteint sa charge maximale !");
        }
    }
    public void reduireCharge() {
        if (this.chargeActuelle > 0) {
            this.chargeActuelle--;
        } else {
            System.out.println("La charge ne peut pas être réduite en dessous de zéro.");
        }
    }

    public String getNom() {
        return nom;
    }
}
