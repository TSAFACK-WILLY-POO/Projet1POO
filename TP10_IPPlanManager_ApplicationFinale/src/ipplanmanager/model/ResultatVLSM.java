package ipplanmanager;

public class ResultatVLSM {
    private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite; // Cet attribut est crucial pour le TP6
    private String premiereAdresseUtilisable;
    private String derniereAdresseUtilisable;

    public ResultatVLSM(String nomBesoin, String adresseReseau, int cidr, 
                        String masqueDecimal, int capacite, 
                        String premiere, String derniere) {
        this.nomBesoin = nomBesoin;
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.masqueDecimal = masqueDecimal;
        this.capacite = capacite;
        this.premiereAdresseUtilisable = premiere;
        this.derniereAdresseUtilisable = derniere;
    }

    // --- AJOUTER CE GETTER (Indispensable pour le TP6 Section 16) ---
    public int getCapacite() {
        return capacite;
    }

    // --- GETTERS POUR LE NOM (Utile pour la classe VLAN) ---
    public String getNomBesoin() {
        return nomBesoin;
    }

    public void afficher() {
        System.out.println(nomBesoin + " -> " + adresseReseau + "/" + cidr 
                + " | Plage : " + premiereAdresseUtilisable + " - " + derniereAdresseUtilisable 
                + " | Capacité : " + capacite + " hôtes");
    }
}