package ipplanmanager;

import java.util.ArrayList;

public class GestionnaireVLAN {
    private ArrayList<VLAN> vlans;

    public GestionnaireVLAN() {
        vlans = new ArrayList<>();
    }

    public void ajouterVLAN(VLAN vlan) {
        vlans.add(vlan);
    }

    // Méthode demandée (Section 16)
    public void afficherVLANsCritiques() {
        System.out.println("===== ANALYSE DES VLANS CRITIQUES (> 100 hôtes) =====");
        boolean critiqueTrouve = false;
        for (VLAN vlan : vlans) {
            // On vérifie la capacité du réseau associé au VLAN
            if (vlan.getReseauAssocie() != null && vlan.getReseauAssocie().getCapacite() > 100) {
                System.out.println("VLAN critique détecté :");
                System.out.println("VLAN " + vlan.getId() + " - " + vlan.getNom() + " - " + vlan.getReseauAssocie().getCapacite() + " hôtes");critiqueTrouve = true;
            }
        }
        if (!critiqueTrouve) System.out.println("Aucun VLAN critique détecté.");
    }

    // Pour le scénario Université (Section 15) : Trouver la plus grande capacité
    public VLAN obtenirVLANPlusGrand() {
        VLAN plusGrand = null;
        int maxCapacite = -1;
        for (VLAN vlan : vlans) {
            if (vlan.getReseauAssocie() != null && vlan.getReseauAssocie().getCapacite() > maxCapacite) {
                maxCapacite = vlan.getReseauAssocie().getCapacite();
                plusGrand = vlan;
            }
        }
        return plusGrand;
    }

    public void afficherTousLesVLANs() {
        for (VLAN vlan : vlans) {
            vlan.afficher();
            System.out.println("---------------------------------------------------");
        }
    }

    public int obtenirNombreVLANs() {
        return vlans.size();
    }
}