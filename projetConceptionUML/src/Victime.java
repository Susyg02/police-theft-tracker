import java.util.Date;

/**
 * Classe Victime
 * Hérite de Utilisateur et implémente Observer.
 * Représente un utilisateur ayant le rôle de Victime dans une déclaration de vol et reçoit des notifications.
 */


public class Victime extends Utilisateur implements Observer {
    private DeclarationVol declaration;

    public Victime(int idUtilisateur, int numCNI, String nom, String prenom, String adresse, int tel) {
        super(idUtilisateur, numCNI, nom, prenom, adresse, tel);
    }

    public void declarerVol(DeclarationVol dec) {
        this.declaration = dec;
    }

    public DeclarationVol getDeclaration() {
        return this.declaration;
    }

    public void modifierDeclarationVol(Lieu l, Date d) {
        if (this.declaration != null) {
            System.out.println("Modification de la déclaration ID: " + declaration.getIdDec());
            this.declaration.editerDecl(l, d);
        }
    }

    // Implémentation de Observer:  la methode reçoit le message en paramettre
    @Override
    public void update(String message) {
        System.out.println("\n[Notification Victime " + getNom() + "]");
        System.out.println(message);
    }
}