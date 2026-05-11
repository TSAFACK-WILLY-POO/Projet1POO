package ipplanmanager;

public class RecommandationAdministration implements RegleRecommandation {
    @Override
    public Recommandation analyser(VLAN vlan) {
        if (vlan.getNom().toUpperCase().contains("ADMIN")) {
            return new Recommandation("Sécurité Admin", "CRITIQUE", "Limiter l'accès au VLAN " + vlan.getNom() + " aux administrateurs réseau.");
        }
        return null;
    }
}