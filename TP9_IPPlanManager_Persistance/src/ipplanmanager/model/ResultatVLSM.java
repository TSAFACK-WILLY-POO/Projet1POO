package ipplanmanager.model;
public class ResultatVLSM {
    private final String nomBesoin;
    private final String adresseReseau;
    private final int cidr;
    private final int capacite;
    private final int hotesDemandes; // AJOUTÉ : Pour la règle de marge (Section 19)

    // Constructeur mis à jour pour accepter le nombre d'hôtes demandés
    public ResultatVLSM(String nomBesoin, String adresseReseau, int cidr, String masqueDecimal, int capacite, int hotesDemandes, String premiere, String derniere) {
        this.nomBesoin = nomBesoin;
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.capacite = capacite;
        this.hotesDemandes = hotesDemandes; // On enregistre le besoin initial
    }

    // GETTERS (Indispensables pour les règles de recommandation)
    public String getNomBesoin() { return nomBesoin; }
    public String getAdresseReseau() { return adresseReseau; }
    public int getCidr() { return cidr; }
    public int getCapacite() { return capacite; }
    public int getHotesDemandes() { return hotesDemandes; } // CORRIGE L'ERREUR ROUGE

    public void afficher() {
        System.out.println(nomBesoin + " -> " + adresseReseau + "/" + cidr 
                + " | Capacité : " + capacite + " (Besoin : " + hotesDemandes + ")");
    }
}