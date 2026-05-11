package ipplanmanager;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager TP8 : Système Expert =====");
        
        // Scénario demandé : ADMIN, WIFI, SERVEURS, CAMERAS, VOIP
        ArrayList<BesoinReseau> besoins = new ArrayList<>();
        besoins.add(new BesoinReseau("ADMINISTRATION", 50));
        besoins.add(new BesoinReseau("WIFI_INVITES", 120));
        besoins.add(new BesoinReseau("SERVEURS", 20));
        besoins.add(new BesoinReseau("CAMERAS", 80));
        besoins.add(new BesoinReseau("VOIP", 60));

        MoteurVLSM moteur = new MoteurVLSM();
        ArrayList<ResultatVLSM> resultats = moteur.genererPlan("10.0.0.0", besoins);

        GestionnaireVLAN gestion = new GestionnaireVLAN();
        try {
            int id = 10;
            for (ResultatVLSM res : resultats) {
                gestion.ajouterVLAN(new VLAN(id, res.getNomBesoin(), res, "Zone " + res.getNomBesoin()));
                id += 10;
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }

        // ACTIVATION DU MOTEUR D'IA
        MoteurRecommandation moteurIA = new MoteurRecommandation();
        moteurIA.ajouterRegle(new RecommandationWifiInvite());
        moteurIA.ajouterRegle(new RecommandationServeurs());
        moteurIA.ajouterRegle(new RecommandationGrandVLAN());
        moteurIA.ajouterRegle(new RecommandationAdministration());

        // ANALYSE
        ArrayList<Recommandation> conseils = moteurIA.analyserVLANs(gestion.getVlans());
        moteurIA.afficherRecommandations(conseils);
    }
}