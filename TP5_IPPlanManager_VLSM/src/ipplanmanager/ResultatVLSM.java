package ipplanmanager;

public class ResultatVLSM {
    private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite;
    // Nouveaux attributs (Section 16)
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

    public void afficher() {
        // Affichage mis à jour selon le format demandé (Section 16)
        System.out.println(nomBesoin + " -> " + adresseReseau + "/" + cidr 
                + " | Plage : " + premiereAdresseUtilisable + " - " + derniereAdresseUtilisable 
                + " | Capacité : " + capacite + " hôtes");
    }
}