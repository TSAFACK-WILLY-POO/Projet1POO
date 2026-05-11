package ipplanmanager;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        MoteurVLSM moteur = new MoteurVLSM();

        // SCÉNARIO 2 : PETITE ENTREPRISE
        System.out.println("===== SCÉNARIO 2 : PETITE ENTREPRISE =====");
        ArrayList<BesoinReseau> besoinsPME = new ArrayList<>();
        besoinsPME.add(new BesoinReseau("ADMIN", 25));
        besoinsPME.add(new BesoinReseau("COMPTABILITE", 12));
        besoinsPME.add(new BesoinReseau("WIFI_INVITES", 40));
        besoinsPME.add(new BesoinReseau("SERVEURS", 8));

        ArrayList<ResultatVLSM> resPME = moteur.genererPlan("192.168.10.0", besoinsPME);
        for (ResultatVLSM r : resPME) r.afficher();

        System.out.println();

        // SCÉNARIO 3 : CAMPUS
        System.out.println("===== SCÉNARIO 3 : CAMPUS =====");
        ArrayList<BesoinReseau> besoinsCampus = new ArrayList<>();
        besoinsCampus.add(new BesoinReseau("ETUDIANTS", 500));
        besoinsCampus.add(new BesoinReseau("PERSONNEL", 120));
        besoinsCampus.add(new BesoinReseau("LABORATOIRE", 60));
        besoinsCampus.add(new BesoinReseau("ADMINISTRATION", 40));
        besoinsCampus.add(new BesoinReseau("WIFI_PUBLIC", 200));

        ArrayList<ResultatVLSM> resCampus = moteur.genererPlan("10.0.0.0", besoinsCampus);
        for (ResultatVLSM r : resCampus) r.afficher();
    }
}