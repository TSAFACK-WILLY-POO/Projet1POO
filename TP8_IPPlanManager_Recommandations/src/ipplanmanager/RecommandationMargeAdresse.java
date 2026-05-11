package ipplanmanager;

public class RecommandationMargeAdresse implements RegleRecommandation {
    @Override
    public Recommandation analyser(VLAN vlan) {
        if (vlan.getReseauAssocie() != null) {
            int capacite = vlan.getReseauAssocie().getCapacite();
            int demande = vlan.getReseauAssocie().getHotesDemandes();
            int marge = capacite - demande;

            // Si la marge est faible (moins de 10% de la demande ou moins de 10 hôtes)
            if (marge < 10) {
                return new Recommandation(
                    "Marge de croissance faible",
                    "MOYENNE",
                    "Le VLAN " + vlan.getNom() + " n'a que " + marge + " adresses de libre. Prévoyez un réseau plus large pour l'évolution."
                );
            }
        }
        return null;
    }
}