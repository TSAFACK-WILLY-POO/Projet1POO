package ipplanmanager;
import java.util.ArrayList;

public class MoteurRecommandation {
    // Liste des règles à appliquer
    private ArrayList<RegleRecommandation> regles = new ArrayList<>();

    // Pour ajouter une règle (utilisé dans ton Main)
    public void ajouterRegle(RegleRecommandation regle) {
        regles.add(regle);
    }

    // CETTE MÉTHODE CORRIGE L'ERREUR ROUGE "analyserVLANs"
    public ArrayList<Recommandation> analyserVLANs(ArrayList<VLAN> vlans) {
        ArrayList<Recommandation> recommandations = new ArrayList<>();
        
        for (VLAN vlan : vlans) {
            for (RegleRecommandation regle : regles) {
                Recommandation rec = regle.analyser(vlan);
                if (rec != null) {
                    recommandations.add(rec);
                }
            }
        }
        return recommandations;
    }

    // CETTE MÉTHODE CORRIGE L'ERREUR ROUGE "afficherRecommandations"
    public void afficherRecommandations(ArrayList<Recommandation> recs) {
        if (recs.isEmpty()) {
            System.out.println("Aucune recommandation particuliere.");
        } else {
            for (Recommandation r : recs) {
                System.out.println("[" + r.getPriorite() + "] " + r.getTitre() + " : " + r.getMessage());
            }
        }
    }
}