import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Calendar;

public class RQV {
    private int idRQV;
    private Date dateRQV;

    private List<DeclarationVol> nouvellesDeclarations;
    private List<DeclarationVol> miseAJourDeclarations;
    private List<DeclarationVol> resoluesDeclarations;

    private static int compteurIdRQV = 1;

    public RQV(Date dateRQV) {
        this.idRQV = compteurIdRQV++;
        this.dateRQV = dateRQV;
        this.nouvellesDeclarations = new ArrayList<>();
        this.miseAJourDeclarations = new ArrayList<>();
        this.resoluesDeclarations = new ArrayList<>();
    }

    /**
     * Analyse une liste globale de déclarations pour remplir le rapport
     * selon la date du jour du RQV.
     */
    public void genererRapport(List<DeclarationVol> toutesLesDeclarations) {
        for (DeclarationVol dec : toutesLesDeclarations) {
            // On vérifie si la déclaration concerne la date du RQV
            if (isSameDay(dec.getDateCreation(), dateRQV)) {
                nouvellesDeclarations.add(dec);
            }

            // Si elle a été modifiée aujourd'hui mais n'est pas nouvelle
            if (isSameDay(dec.getDateDerniereModification(), dateRQV) && !nouvellesDeclarations.contains(dec)) {
                if (dec.getEtatDecl() == EtatDecl.RÉSOLUE) {
                    resoluesDeclarations.add(dec);
                } else {
                    miseAJourDeclarations.add(dec);
                }
            }
        }
    }

    /**
     * Simule la création du document (édition du rapport)
     */
    public void afficherRQV() {
        System.out.println("--- RAPPORT QUOTIDIEN DE VOL du " + dateRQV + " ---");
        System.out.println("Nouvelles plaintes : " + nouvellesDeclarations.size());
        System.out.println("Mises à jour : " + miseAJourDeclarations.size());
        System.out.println("Affaires résolues : " + resoluesDeclarations.size());
        System.out.println("-------------------------------------------");
    }

    // Méthode utilitaire pour comparer les dates (sans les heures)
    private boolean isSameDay(Object dateObj, Date targetDate) {
        return dateObj.toString().contains(targetDate.toString());
    }

    public List<DeclarationVol> getNouvellesDeclarations() { return nouvellesDeclarations; }
    public List<DeclarationVol> getMiseAJourDeclarations() { return miseAJourDeclarations; }
    public List<DeclarationVol> getResoluesDeclarations() { return resoluesDeclarations; }
}