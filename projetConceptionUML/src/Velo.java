import java.util.Date;

public class Velo extends ProprieteVole {
    // Attribut spécifique aux vélos
    private String numSerie;

    // Constructeur
    public Velo(String description, String couleur, String marque, String numSerie) {
        super(description, couleur, marque);
        this.numSerie
                = numSerie
        ;
    }

    // Implémentation de la méthode abstraite
    @Override
    public String getTypePropriete() {
        return "Vélo";
    }

    // Getter et Setter spécifique
    public String getnumSerie
    () { return numSerie
            ; }
    public void setnumSerie
            (String numSerie
            ) { this.numSerie
            = numSerie
    ; }

    // Redéfinition de l'affichage
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Numéro de série: " + numSerie
        );
    }
}