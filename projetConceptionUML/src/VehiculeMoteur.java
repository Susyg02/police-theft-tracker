public class VehiculeMoteur extends ProprieteVole {
    // Attribut spécifique aux véhicules
    private String matricule;

    // Constructeur
    public VehiculeMoteur(String description, String couleur, String marque, String matricule) {
        super(description, couleur, marque);
        this.matricule = matricule;
    }

    // Implémentation de la méthode abstraite
    @Override
    public String getTypePropriete() {
        return "Véhicule à moteur";
    }

    // Getter et Setter spécifique
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    // Redéfinition de l'affichage
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule: " + matricule);
    }
}