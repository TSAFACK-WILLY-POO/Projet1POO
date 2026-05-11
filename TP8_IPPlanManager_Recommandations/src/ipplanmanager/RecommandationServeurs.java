package ipplanmanager; 
public class RecommandationServeurs implements RegleRecommandation { 
@Override 
    public Recommandation analyser(VLAN vlan) { 
    if (vlan.getNom().toUpperCase().contains("SERVEUR")) { 
        return new Recommandation("Protection du VLAN Serveurs","ÉLEVÉE","Le VLAN " + vlan.getNom() + " doit être protégé pardes ACL et surveillé en priorité.");  
    } 
    return null; 
    } 
} 