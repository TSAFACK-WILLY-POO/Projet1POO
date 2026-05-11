package ipplanmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MoteurVLSM {
    public ArrayList<ResultatVLSM> genererPlan(String adresseDepart, ArrayList<BesoinReseau> besoins) {
        ArrayList<ResultatVLSM> resultats = new ArrayList<>();

        // Tri décroissant
        Collections.sort(besoins, (BesoinReseau b1, BesoinReseau b2) -> b2.getNombreHotes() - b1.getNombreHotes());

        int adresseCourante = CalculateurReseau.convertirIpEnEntier(adresseDepart);
        for (BesoinReseau besoin : besoins) {
            int cidr = CalculateurReseau.calculerCidrPourHotes(besoin.getNombreHotes());
            int capacite = CalculateurReseau.calculerNombreHotes(cidr);
            String masque = CalculateurReseau.obtenirMasqueDecimal(cidr);
            String adresseReseau = CalculateurReseau.convertirEntierEnIp(adresseCourante);
            
            // Calcul de la plage utilisable
            String premiere = CalculateurReseau.calculerPremiereAdresseUtilisable(adresseReseau);
            String derniere = CalculateurReseau.calculerDerniereAdresseUtilisable(adresseReseau, cidr);

            ResultatVLSM resultat = new ResultatVLSM(besoin.getNom(), adresseReseau, cidr, masque, capacite, premiere, derniere);
            resultats.add(resultat);

            adresseCourante += CalculateurReseau.calculerTailleBloc(cidr);
        }
        return resultats;
    }
}