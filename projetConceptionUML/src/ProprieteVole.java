
import java.util.Date;

// ProprieteVole.java
public abstract class ProprieteVole {
    // Attributs
    private String description;
    private String couleur;
    private String marque;

    // Constructeur
    public ProprieteVole(String description, String couleur, String marque) {
        this.description = description;
        this.couleur = couleur;
        this.marque = marque;
    }

    // Getters et Setters
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }


    public String getCouleur() {
        return couleur;
    }
    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    // Méthode abstraite pour le type
    public abstract String getTypePropriete();

    // Affichage des informations
    public void afficherInfos() {
        System.out.println("Type: " + getTypePropriete());
        System.out.println("Marque: " + marque);
        System.out.println("Couleur: " + couleur);
        System.out.println("Description: " + description);
    }
}