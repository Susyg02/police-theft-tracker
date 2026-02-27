import java.util.Date;

/**
 * Classe Temoin
 * Hérite de la classe abstraite Utilisateur.
 * Représente un utilisateur ayant le rôle de témoin dans une déclaration de vol.
 */
public class Temoin extends Utilisateur {
    // Attribut pour stocker l'objet DeclarationVol lié au témoignage
    private DeclarationVol declarationLiee;

    public Temoin(int idUtilisateur, int numCNI, String nom, String prenom, String adresse, int tel) {
        super(idUtilisateur, numCNI, nom, prenom, adresse, tel);
    }

    // Reçoit l'objet réel lors du témoignage
    public void temoignerVol(DeclarationVol dec) {
        this.declarationLiee = dec;
    }

    // Permet de retourner l'instance de la déclaration
    public DeclarationVol getDeclaration() {
        return this.declarationLiee;
    }

    public void modifierTemoignageVol(Lieu l, Date d) {
        if (this.declarationLiee != null) {
            System.out.println("Modification du témoignage sur la déclaration ID: " + declarationLiee.getIdDec());
            this.declarationLiee.editerDecl(l,d);
        }
    }
}