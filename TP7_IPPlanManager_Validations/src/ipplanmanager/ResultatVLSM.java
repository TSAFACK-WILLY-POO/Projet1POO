package ipplanmanager;

public class ResultatVLSM {
    private String nomBesoin;
    private String adresseReseau;
    private int cidr;
    private String masqueDecimal;
    private int capacite;
    private String premiereAdresseUtilisable;
    private String derniereAdresseUtilisable;

    public ResultatVLSM(String nomBesoin, String adresseReseau, int cidr, String masqueDecimal, int capacite, String premiere, String derniere) {
        this.nomBesoin = nomBesoin;
        this.adresseReseau = adresseReseau;
        this.cidr = cidr;
        this.masqueDecimal = masqueDecimal;
        this.capacite = capacite;
        this.premiereAdresseUtilisable = premiere;
        this.derniereAdresseUtilisable = derniere;
    }

    ResultatVLSM(String nom, String adresseReseau, int cidr, String masque, String capacite, String premiere, String derniere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getNomBesoin() { return nomBesoin; }
    public String getAdresseReseau() { return adresseReseau; }
    public int getCidr() { return cidr; }
    public int getCapacite() { return capacite; }

    public void afficher() {
        System.out.println(nomBesoin + " -> " + adresseReseau + "/" + cidr 
                + " | Capacité : " + capacite + " hôtes");
    }
}