package ipplanmanager;

public class Main {
    public static void main(String[] args) {
        InfrastructureReseau infrastructure = new InfrastructureReseau("Infrastructure YFY");

        ReseauIP reseauAdmin = new ReseauIP("192.168.1.0",24,"Réseau administration");
        ReseauIP reseauTech = new ReseauIP("192.168.2.0",24,"Réseau technique");

        SousReseau admin = new SousReseau("ADMIN",reseauAdmin);
        SousReseau tech = new SousReseau("TECH",reseauTech);

        infrastructure.ajouterSousReseau(admin);
        infrastructure.ajouterSousReseau(tech);

        // AJOUT 3e SOUS-RÉSEAU (WiFi)
        ReseauIP reseauWiFi = new ReseauIP("192.168.3.0", 24, "Réseau WiFi");
        SousReseau wifi = new SousReseau("WIFI", reseauWiFi);
        infrastructure.ajouterSousReseau(wifi);

        AdresseIP ip1 = new AdresseIP("192.168.1.1");
        AdresseIP ip2 = new AdresseIP("10.0.0.1");

        InterfaceReseau eth0 = new InterfaceReseau("eth0", ip1);
        InterfaceReseau eth1 = new InterfaceReseau("eth1", ip2);

        eth0.activer();
        eth1.activer();

        Equipement routeur = new Equipement("R1_EDGE","Routeur");
        routeur.ajouterInterface(eth0);
        routeur.ajouterInterface(eth1);

        infrastructure.ajouterEquipement(routeur);

        // SWITCH + SERVEUR + AUTRES ÉQUIPEMENTS
        Equipement switch1 = new Equipement("SW1_CORE", "Switch");
        Equipement serveur1 = new Equipement("SRV_WEB", "Serveur");

        Equipement pc1 = new Equipement("PC1", "Ordinateur");
        Equipement pc2 = new Equipement("PC2", "Ordinateur");
        Equipement pc3 = new Equipement("PC3", "Ordinateur");
        Equipement pc4 = new Equipement("PC4", "Ordinateur");
        Equipement pc5 = new Equipement("PC5", "Ordinateur");

        // Interfaces multiples pour chaque équipement
        pc1.ajouterInterface(new InterfaceReseau("eth0", new AdresseIP("192.168.3.10")));
        pc1.ajouterInterface(new InterfaceReseau("wifi0", new AdresseIP("192.168.3.11")));

        pc2.ajouterInterface(new InterfaceReseau("eth0", new AdresseIP("192.168.3.12")));
        pc2.ajouterInterface(new InterfaceReseau("wifi0", new AdresseIP("192.168.3.13")));

        pc3.ajouterInterface(new InterfaceReseau("eth0", new AdresseIP("192.168.3.14")));
        pc3.ajouterInterface(new InterfaceReseau("wifi0", new AdresseIP("192.168.3.15")));

        pc4.ajouterInterface(new InterfaceReseau("eth0", new AdresseIP("192.168.3.16")));
        pc4.ajouterInterface(new InterfaceReseau("wifi0", new AdresseIP("192.168.3.17")));

        pc5.ajouterInterface(new InterfaceReseau("eth0", new AdresseIP("192.168.3.18")));
        pc5.ajouterInterface(new InterfaceReseau("wifi0", new AdresseIP("192.168.3.19")));

        switch1.ajouterInterface(new InterfaceReseau("port1", new AdresseIP("192.168.1.2")));
        switch1.ajouterInterface(new InterfaceReseau("port2", new AdresseIP("192.168.2.2")));

        serveur1.ajouterInterface(new InterfaceReseau("eth0", new AdresseIP("192.168.1.100")));
        serveur1.ajouterInterface(new InterfaceReseau("eth1", new AdresseIP("192.168.2.100")));

        // Ajout des équipements
        infrastructure.ajouterEquipement(switch1);
        infrastructure.ajouterEquipement(serveur1);
        infrastructure.ajouterEquipement(pc1);
        infrastructure.ajouterEquipement(pc2);
        infrastructure.ajouterEquipement(pc3);
        infrastructure.ajouterEquipement(pc4);
        infrastructure.ajouterEquipement(pc5);

        // Affichage
        infrastructure.afficher();

        // (optionnel si prof demande test)
        infrastructure.rechercherEquipement("SRV_WEB");
    }
}