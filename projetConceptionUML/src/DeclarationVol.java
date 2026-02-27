import java.util.Date;
import java.time.LocalDateTime;

public class DeclarationVol {
    private int idDec;
    private LocalDateTime heureVol;
    private Date dateVol;
    private Lieu lieuVol;
    private EtatDecl etatDecl;
    private LocalDateTime dateDerniereModification;
    private LocalDateTime dateCreation;

    private static int compteurIdDecl = 1;

    // Associations
    private Utilisateur declarant;
    private ProprieteVole objetVole;

    public DeclarationVol(Date dateVol, LocalDateTime heureVol, Lieu lieu, Utilisateur utilisateur, ProprieteVole propriete) {
        this.idDec = compteurIdDecl++;
        this.dateVol = dateVol;
        this.heureVol = heureVol;
        this.lieuVol = lieu;
        this.declarant = utilisateur;
        this.objetVole = propriete;

        // Initialisation automatique
        this.etatDecl = EtatDecl.EN_COURS;
        this.dateCreation = LocalDateTime.now();
        this.dateDerniereModification = LocalDateTime.now();
    }

    /**
     * Permet de modifier les informations de la déclaration.
     * Met à jour automatiquement la date de dernière modification.
     */
    public void editerDecl(Lieu nouveauLieu, Date nouvelleDate) {
        this.lieuVol = nouveauLieu;
        this.dateVol = nouvelleDate;
        actualiserModification(); // mise à dour de la date de la dernière modification
        System.out.println("Déclaration mise à jour.");
    }

    /**
     * Change l'état (EN_COURS, RÉSOLUE, etc.)
     */
    public void changerEtat(EtatDecl nouvelEtat) {
        this.etatDecl = nouvelEtat;
        actualiserModification();
    }

    public void supprimerDecl() {
        this.etatDecl = EtatDecl.SUPPRIMÉE;
        actualiserModification();
        System.out.println("La déclaration n°" + this.idDec + " a été marquée comme SUPPRIMÉE le " + this.dateDerniereModification);
    }

    /**
     * Méthode interne pour centraliser la mise à jour du timestamp
     */
    private void actualiserModification() {
        this.dateDerniereModification = LocalDateTime.now();
    }

    public int getIdDec() { return idDec; }
    public EtatDecl getEtatDecl() { return etatDecl; }
    public LocalDateTime getDateDerniereModification() { return dateDerniereModification; }
    public LocalDateTime getDateCreation() { return dateCreation; }
    public Utilisateur getDeclarant() { return declarant; }
    public ProprieteVole getObjetVole() { return objetVole; }
}