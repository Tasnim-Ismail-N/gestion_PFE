public class Projet {
    private String id;
    private String titre;
    private String specialite;
    private Encadrant encadrant;
    private Etudiant etudiantAffecte;

    public Projet(String id, String titre, String specialite) {
        this.id = id;
        this.titre = titre;
        this.specialite = specialite;
    }

    public void affecterEtudiant(Etudiant etudiant) throws Exception {
        if (etudiant.getSpecialite().equals(this.specialite) && etudiant.sontPrerequisValides()) {
            this.etudiantAffecte = etudiant;
        } else {
            throw new Exception("Erreur : L'étudiant ne remplit pas les conditions pour ce projet !");
        }
    }

    public void assignerEncadrant(Encadrant encadrant) throws Exception {
        if (encadrant.estDisponible()) {
            this.encadrant = encadrant;
            encadrant.augmenterCharge();
        } else {
            throw new Exception("Erreur : L'encadrant n'est pas disponible.");
        }
    }

    public void changerEncadrant(Encadrant nouveauEncadrant) throws Exception {
        if (nouveauEncadrant.estDisponible()) {
            if (this.encadrant != null) {
                this.encadrant.reduireCharge();
            }
            this.encadrant = nouveauEncadrant;
            nouveauEncadrant.augmenterCharge();  // Affecter la nouvelle charge de l'encadrant
        } else {
            throw new Exception("Erreur : Le nouvel encadrant n'est pas disponible.");
        }
    }

    public String getTitre() {
        return titre;
    }

    public Encadrant getEncadrant() {
        return encadrant;
    }

    public Etudiant getEtudiantAffecte() {
        return etudiantAffecte;
    }
}
