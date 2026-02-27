import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Policier extends Utilisateur {
    private int idPolicier;
    private String motDePasse;

    public Policier(int idUtilisateur, int numCNI, String nom, String prenom, String adresse, int tel, int idPolicier, String motDePasse) {
        super(idUtilisateur, numCNI, nom, prenom, adresse, tel);
        this.idPolicier = idPolicier;
        this.motDePasse = motDePasse;
    }

    /**
     * Méthode d'authentification pour verifier le mot de passe.
     */
    public boolean sAuthentifier(String mdp) {
        return this.motDePasse.equals(mdp);
    }

    /**
     * Crée et remplit un Rapport Quotidien de Vol (RQV).
     */
    public RQV creerRQV(Date dateRapport, List<DeclarationVol> toutesLesDeclarations) {
        // 1. Création d'une nouvelle instance de RQV avec un ID (ici simplifié à 1)
        RQV nouveauRapport = new RQV(dateRapport);

        // 2. On utilise la logique de filtrage interne du RQV pour catégoriser les listes
        // (Nouvelles, Mises à jour, Résolues)
        nouveauRapport.genererRapport(toutesLesDeclarations);

        // 3. On affiche ou on génère le document visuel
        nouveauRapport.afficherRQV();

        return nouveauRapport;
    }

    /**
     * Marque un véhicule comme retrouvé et change l'état de la déclaration associée.
     */
    public void marquerRetrouve(DeclarationVol declaration) {
        declaration.changerEtat(EtatDecl.RÉSOLUE);
        System.out.println("Le véhicule de la déclaration " + declaration.getIdDec() + " a été marqué comme retrouvé.");
    }


    public int getIdPolicier() { return idPolicier; }

    public void setIdPolicier(int idPolicier) { this.idPolicier = idPolicier; }
}