package ipplanmanager;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== TP2 : Encapsulation et Validation =====");

        AdresseIP ip1 = new AdresseIP("192.168.1.1");
        AdresseIP ip2 = new AdresseIP(""); 
        AdresseIP ip3 = new AdresseIP(null);

        InterfaceReseau interface1 = new InterfaceReseau("eth0", ip1);
        InterfaceReseau interface2 = new InterfaceReseau("", ip2);
        interface1.activer();

        Equipement routeur = new Equipement("R1_EDGE", "Routeur", interface1);
        Equipement serveur = new Equipement("", "", interface2);
        
        Equipement posteTravail = new Equipement("PC-01", "Workstation", new InterfaceReseau("wlan0", new AdresseIP("10.0.0.15")));

        ReseauIP reseau1 = new ReseauIP("192.168.1.0", 24, "Réseau principal");
        ReseauIP reseau2 = new ReseauIP("", 55, "");

        System.out.println("\n--- Tests des setters et modifications ---");
        serveur.setNom("SRV-DATA");
        serveur.setType("Serveur Stockage");
        serveur.getInterfacePrincipale().getAdresseIP().setValeur("192.168.1.200");
        serveur.getInterfacePrincipale().activer();

        System.out.println("\n----- Réseaux -----");
        reseau1.afficher();
        System.out.println();
        reseau2.afficher();

        System.out.println("\n----- Équipements -----");
        routeur.afficher();
        System.out.println();
        serveur.afficher();
        System.out.println();
        posteTravail.afficher();
    }
}