package ipplanmanager.service;
import ipplanmanager.model.ResultatVLSM;
import ipplanmanager.model.BesoinReseau;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MoteurVLSM {

    public ArrayList<ResultatVLSM> genererPlan(String adresseDepart, ArrayList<BesoinReseau> besoins) {
        ArrayList<ResultatVLSM> resultats = new ArrayList<>();
        
        // 1. Trier les besoins du plus grand au plus petit (indispensable pour le VLSM)
        Collections.sort(besoins, new Comparator<BesoinReseau>() {
            @Override
            public int compare(BesoinReseau b1, BesoinReseau b2) {
                return Integer.compare(b2.getNombreHotes(), b1.getNombreHotes());
            }
        });

        int adresseCouranteEntier = CalculateurReseau.convertirIpEnEntier(adresseDepart);

        for (BesoinReseau besoin : besoins) {
            // 2. Calculer les paramètres réseau pour ce besoin
            int cidr = CalculateurReseau.calculerCidrPourHotes(besoin.getNombreHotes());
            int tailleBloc = CalculateurReseau.calculerTailleBloc(cidr);
            int capacite = tailleBloc - 2;

            // 3. Formater les adresses en String pour le résultat
            String adresseReseau = convertirEntierEnIp(adresseCouranteEntier);
            String masque = calculerMasqueDecimal(cidr);
            String premiereIP = convertirEntierEnIp(adresseCouranteEntier + 1);
            String derniereIP = convertirEntierEnIp(adresseCouranteEntier + capacite);

            // 4. CRÉATION DU RÉSULTAT (Mise à jour TP8 avec besoin.getNombreHotes())
            ResultatVLSM res = new ResultatVLSM(
                besoin.getNom(),
                adresseReseau,
                cidr,
                masque,
                capacite,
                besoin.getNombreHotes(), // C'est ici qu'on injecte la donnée pour la règle de marge
                premiereIP,
                derniereIP
            );

            resultats.add(res);

            // 5. Passer au bloc d'adresses suivant
            adresseCouranteEntier += tailleBloc;
        }

        return resultats;
    }

    // Méthodes utilitaires pour la conversion (si tu ne les as pas déjà dans CalculateurReseau)
    private String convertirEntierEnIp(int ip) {
        return ((ip >> 24) & 0xFF) + "." +
               ((ip >> 16) & 0xFF) + "." +
               ((ip >> 8) & 0xFF) + "." +
               (ip & 0xFF);
    }

    private String calculerMasqueDecimal(int cidr) {
        int masque = 0xFFFFFFFF << (32 - cidr);
        return convertirEntierEnIp(masque);
    }
}