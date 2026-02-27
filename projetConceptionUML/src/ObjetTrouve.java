import java.util.ArrayList;
import java.util.List;

public class ObjetTrouve {
    private List<Observer> observers = new ArrayList<>();
    private ProprieteVole propriete;

    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    // Informe tous les observateurs enregistrés
    public void notifyObservers() {
        for (Observer observer : observers) {
            String message = "ALERTE : Un objet correspondant à ["
                    + propriete.getDescription() + ", couleur: " + propriete.getCouleur()
                    + ", marque: " + propriete.getMarque() + "] a été retrouvé !";

            observer.update(message);
        }
    }

    /**
     * Simule l'enregistrement d'un objet trouvé par la police.
     * Déclenche automatiquement la notification.
     */
    public void enregistrerObjetRetrouve(ProprieteVole propriete) {
        this.propriete = propriete;
        System.out.println("\n[Système Objets Trouvés] Nouvel objet enregistré : " + this.propriete);
        notifyObservers();
    }
}