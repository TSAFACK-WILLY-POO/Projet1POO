package ipplanmanager;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager TP6 : SCÉNARIO UNIVERSITÉ =====");
        
        // 1. Définition des besoins de l'université
        ArrayList<BesoinReseau> besoinsUni = new ArrayList<>();
        besoinsUni.add(new BesoinReseau("ETUDIANTS", 500));
        besoinsUni.add(new BesoinReseau("ENSEIGNANTS", 120));
        besoinsUni.add(new BesoinReseau("LABORATOIRES", 60));
        besoinsUni.add(new BesoinReseau("WIFI_PUBLIC", 200));
        besoinsUni.add(new BesoinReseau("SERVEURS", 30));

        // 2. Calcul du plan VLSM
        MoteurVLSM moteur = new MoteurVLSM();
        // On part d'une adresse de classe A privée pour un campus
        ArrayList<ResultatVLSM> resultats = moteur.genererPlan("10.0.0.0", besoinsUni);

        // 3. Génération automatique des VLANs
        GestionnaireVLAN gestionnaire = new GestionnaireVLAN();
        int idVlanCourant = 10;
        
        for (ResultatVLSM res : resultats) {VLAN vlan = new VLAN(idVlanCourant, res.getNomBesoin(), res, "Réseau logique pour le service " + res.getNomBesoin());
            gestionnaire.ajouterVLAN(vlan);
            idVlanCourant += 10; // Incrémentation standard des IDs de VLAN
        }

        // 4. Affichages des résultats demandés
        System.out.println("\n--- LISTE DES VLANS GÉNÉRÉS ---");
        gestionnaire.afficherTousLesVLANs();

        System.out.println("\n--- STATISTIQUES DU RÉSEAU ---");
        System.out.println("Nombre total de VLANs : " + gestionnaire.obtenirNombreVLANs());
        
        // Affichage des VLANs critiques (Section 16)
        gestionnaire.afficherVLANsCritiques();

        // Affichage du VLAN le plus large
        VLAN topVlan = gestionnaire.obtenirVLANPlusGrand();
        if (topVlan != null) {
            System.out.println("\nVLAN avec la plus grande capacité :");
            System.out.println("=> " + topVlan.getNom() + " (" + topVlan.getReseauAssocie().getCapacite() + " hôtes)");
        }
    }
}