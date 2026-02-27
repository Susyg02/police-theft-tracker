import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.time.LocalDateTime;


public class testSysteme {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("--- Test Système ---");
        System.out.println();

    
        // Initialisation
        // --------------------------------------------
        
        // Création d'un lieu
        Lieu lieuToulouse1 = new Lieu(10, "Toulouse", 31000);
        Lieu lieuToulouse2 = new Lieu(5, "Toulouse", 31500);

        // Création des utilisateurs
        Policier agentDupont = new Policier(1, 123456, "Dupont", "Jean", "rue Toulouse 1", 0102030405, 999, "admin123");
        Victime victimeAlice = new Victime(2, 987654, "Martin", "Alice", "rue Toulouse 2", 0606060606);
        Victime victimeMilena = new Victime(2, 987654, "Martin", "Alice", "rue Toulouse 2", 0606060606);
        Temoin temoinBob = new Temoin(3, 456123, "Durand", "Bob", "rue Toulouse 3", 0707070707);


        List<DeclarationVol> baseDeDonneesDeclarations = new ArrayList<>();

    
        // Création de déclarations (scénario victime et témoin)
        // --------------------------------------------
        System.out.println("Création de déclarations (scénario victime et témoin)");
        System.out.println();

        // Cas 1 : Vol de Vélo (victime)
        System.out.println("Cas 1 : Vol de Vélo (victime)");
        Velo veloAlice = new Velo("Vélo Rouge Sport", "Rouge", "Decathlon", "SN-12345-X");
        DeclarationVol declaration1 = new DeclarationVol(
                new Date(),
                LocalDateTime.now(),
                lieuToulouse1,
                victimeAlice,
                veloAlice
        );

        // Enregistrement déclaration (Victime)
        victimeAlice.declarerVol(declaration1);
        baseDeDonneesDeclarations.add(declaration1);
        System.out.println("Déclaration 1 créée (Vélo) - ID: " + declaration1.getIdDec());


        // Cas 2 : Vol de Voiture (On utilise une Victime et  un Témoin)
        System.out.println("Cas 2 : Vol de Voiture (Victime et Témoin)");
        // Victime
        VehiculeMoteur voiture = new VehiculeMoteur("Clio Grise 2020", "Gris", "Renault", "AB-123-CD");
        DeclarationVol declaration2 = new DeclarationVol(
                new Date(),
                LocalDateTime.now().minusHours(2),
                lieuToulouse2,
                victimeMilena,
                voiture
        );
        baseDeDonneesDeclarations.add(declaration2);

        // Témoin
        temoinBob.temoignerVol(declaration2);
        System.out.println("Déclaration 2 créée (Voiture) - ID: " + declaration2.getIdDec());

        
        // Modification d'une déclaration (scénario édition déclaration)
        // --------------------------------------------
        System.out.println("\nModification d'une déclaration");

        // Alice change d'adresse pour le vélo
        System.out.println("Date avant modification: " + declaration1.getDateDerniereModification());
        Lieu nouveauLieu = new Lieu(12, "Paris", 75001); // Nouveau # de rue
        victimeAlice.modifierDeclarationVol(nouveauLieu, new Date());
        System.out.println("Date avant après modification" + declaration1.getDateDerniereModification());
      
        // Test du pattern observer (scénario d'un objet trouvé)
        // --------------------------------------------

        System.out.println("\nTest système Objets Trouvés (Observer). Cas où La police a retrouvé un vélo" );
        
        // Initialisation du système d'objets trouvés
        ObjetTrouve systemeObjetTrouve = new ObjetTrouve();
        
        // Alice s'abonne aux notifications
        systemeObjetTrouve.attach(victimeAlice);
        Velo veloTrouve = new Velo("VTT Rouge Sport", "Rouge", "Decathlon", "SN-??-??");
        
        // Notification
        systemeObjetTrouve.enregistrerObjetRetrouve(veloTrouve);


        // 5. Action agent policier (scénario géneration RQV)
        // --------------------------------------------
                System.out.println("\nActions du Policier (RQV et Résolution)");

        // Authentification
        if (agentDupont.sAuthentifier("admin123")) {
            System.out.println("Agent " + agentDupont.getNom() + " authentifié avec succès.");

            // L'agent confirme que le vélo est bien celui d'Alice
            agentDupont.marquerRetrouve(declaration1); // declaration ID 1: RÉSOLUE

            // Génération du RQV pour Aujourd'hui
            System.out.println("\nGénération du RQV du jour");
            
            RQV rapportDuJour = agentDupont.creerRQV(new Date(), baseDeDonneesDeclarations);
            
            
        } else {
            System.out.println("Échec authentification policier.");
        }


    }
}
