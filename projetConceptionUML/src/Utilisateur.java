/**
 * Classe Abstraite Utilisateur
 * Définit les attributs communs à tous les types d'utilisateurs (Victime, Temoigne, Policier).
 * Implémente l'encapsulation (attributs privés + méthodes publiques).
 */
public abstract class Utilisateur {

    private int idUtilisateur;
    private int numCNI;
    private String nom;
    private String prenom;
    private String adresse;
    private int tel;

    // Protégé pour être appelé uniquement par les sous-classes
    protected Utilisateur(int idUtilisateur, int numCNI, String nom, String prenom, String adresse, int tel) {
        this.idUtilisateur = idUtilisateur;
        this.numCNI = numCNI;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.tel = tel;
    }
    // getters
    public int getIdUtilisateur() {
        return idUtilisateur;
    }

    public int getNumCNI() {
        return numCNI;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public int getTel() {
        return tel;
    }
    // Setters
    public void setIdUtilisateur(int idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
    public void setNumCNI(int numCNI) {
        this.numCNI = numCNI;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public void setTel(int tel) {
        this.tel = tel;
    }

    // Méthode abstraite pour forcer l'affichage du rôle spécifique
    // public abstract String getRole();

}
