package ipplanmanager.service;
import ipplanmanager.model.Recommandation;
import ipplanmanager.model.VLAN;
public class RecommandationWifiInvite extends RegleRecommandation {
    @Override
    public Recommandation analyser(VLAN vlan) {
        if (vlan.getNom().toUpperCase().contains("WIFI")) {
            return new Recommandation("Isolation WiFi", "ÉLEVÉE", "Le VLAN " + vlan.getNom() + " doit être isolé.");
        }
        return null;
    }
}