package ipplanmanager;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager : TP7 - Validations =====");
        
        MoteurVLSM moteur = new MoteurVLSM();
        ValidateurPlanAdressage validateur = new ValidateurPlanAdressage();
        
        // --- TEST 1 : CAS NORMAL ---
        ArrayList<BesoinReseau> besoins = new ArrayList<>();
        besoins.add(new BesoinReseau("TECH", 120));
        besoins.add(new BesoinReseau("ADMIN", 50));
        
        ArrayList<ResultatVLSM> resultats = moteur.genererPlan("192.168.1.0", besoins);
        
        try {
            validateur.verifierAdresses(resultats);
            validateur.verifierChevauchements(resultats);
            validateur.afficherValidationReussie();
        } catch (Exception e) {
            System.out.println("Erreur innatendue : " + e.getMessage());
        }

        // --- TEST 2 : ADRESSE INVALIDE (Section 17) ---
        System.out.println("\n--- Test Adresse Invalide (192.168.300.0) ---");
        try {
            CalculateurReseau.verifierAdresseIP("192.168.300.0");
        } catch (AdresseIPInvalideException e) {
            System.out.println("Détecté : " + e.getMessage());
        }

        // --- TEST 3 : CONFLIT VLAN (Section 17) ---
        System.out.println("\n--- Test Conflit VLAN (Double ID 10) ---");
        GestionnaireVLAN gestion = new GestionnaireVLAN();
        try {
            gestion.ajouterVLAN(new VLAN(10, "V1", resultats.get(0), ""));
            gestion.ajouterVLAN(new VLAN(10, "V2", resultats.get(1), "")); // Doit échouer
        } catch (ConflitVLANException e) {
            System.out.println("Détecté : " + e.getMessage());
        }
    }
}