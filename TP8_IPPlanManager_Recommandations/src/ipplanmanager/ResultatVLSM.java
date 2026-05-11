package ipplanmanager;

public class ResultatVLSM {
    private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite;
    private int hotesDemandes; // AJOUTÉ : Pour la règle de marge (Section 19)
    private String premiereAdresseUtilisable;
    private String derniereAdresseUtilisable;

    // Constructeur mis à jour pour accepter le nombre d'hôtes demandés
    public ResultatVLSM(String nomBesoin, String adresseReseau, int cidr, String masqueDecimal, int capacite, int hotesDemandes, String premiere, String derniere) {
        this.nomBesoin = nomBesoin;
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.masqueDecimal = masqueDecimal;
        this.capacite = capacite;
        this.hotesDemandes = hotesDemandes; // On enregistre le besoin initial
        this.premiereAdresseUtilisable = premiere;
        this.derniereAdresseUtilisable = derniere;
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