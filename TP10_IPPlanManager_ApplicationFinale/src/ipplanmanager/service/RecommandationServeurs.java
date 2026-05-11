package ipplanmanager.service; 
import ipplanmanager.model.Recommandation;
import ipplanmanager.model.VLAN;
public class RecommandationServeurs extends RegleRecommandation { 
@Override 
    public Recommandation analyser(VLAN vlan) { 
    if (vlan.getNom().toUpperCase().contains("SERVEUR")) { 
        return new Recommandation("Protection du VLAN Serveurs","ÉLEVÉE","Le VLAN " + vlan.getNom() + " doit être protégé pardes ACL et surveillé en priorité.");  
    } 
    return null; 
    } 
} 