package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class  ServeurJWS {
    public static void main(String[] args) {

        String url = "http://localhost:8081/calculatrice";


        System.out.println("Démarrage du service web Calculatrice...");
        System.out.println("URL du service: " + url);

        try {
            // Publication du service web
            Endpoint endpoint = Endpoint.publish(url, new Calculatrice());

            System.out.println("Service web publié avec succès!");
            System.out.println("WSDL disponible à: " + url + "?wsdl");
            System.out.println("Appuyez sur Ctrl+C pour arrêter le serveur...");



            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("Erreur lors du démarrage du serveur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}