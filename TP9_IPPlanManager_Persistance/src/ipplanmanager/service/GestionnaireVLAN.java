package ipplanmanager.service;
import ipplanmanager.exception.ConflitVLANException;
import ipplanmanager.model.VLAN;
import java.util.ArrayList;

public class GestionnaireVLAN {
    // La liste est privée pour la sécurité
    private ArrayList<VLAN> vlans = new ArrayList<>();

    // CETTE MÉTHODE MANQUE SUREMENT CHEZ VOUS :
    public ArrayList<VLAN> getVlans() {
        return vlans;
    }

    public void ajouterVLAN(VLAN vlan) throws ConflitVLANException {
        if (vlan == null) return;
        
        // Vérification des doublons d'ID (TP7)
        for (VLAN v : vlans) {
            if (v.getId() == vlan.getId()) {
                throw new ConflitVLANException("L'ID VLAN " + vlan.getId() + " est déjà utilisé.");
            }
        }
        vlans.add(vlan);
    }

    public void afficherTousLesVLANs() {
        if (vlans.isEmpty()) {
            System.out.println("Aucun VLAN enregistré.");
            return;
        }
        for (VLAN v : vlans) {
            v.afficher();
        }
    }
}