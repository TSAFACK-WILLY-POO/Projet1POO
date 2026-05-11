/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author tsafa
 */
public class Main { 
    public static void main(String[] args) {
        System.out.println("===== IPPlan-Manager: TP1 =====");

        // --- Création des réseaux ---
        ReseauIP lan1 = new ReseauIP("192.168.1.0", 24, "Réseau principal");
        ReseauIP lan2 = new ReseauIP("10.0.0.0", 8, "Réseau secondaire WiFi"); 

        // --- Création des adresses et interfaces ---
        AdresseIP ipR1 = new AdresseIP("192.168.1.1");
        InterfaceReseau eth0R1 = new InterfaceReseau("eth0", ipR1);
        eth0R1.activer();

        
        AdresseIP ipC1 = new AdresseIP("192.168.1.50");
        InterfaceReseau wlan0C1 = new InterfaceReseau("wlan0", ipC1);
        wlan0C1.desactiver(); 

        InterfaceReseau interfaceSansIP = new InterfaceReseau("port1", null);

        // --- Création des équipements ---
        Equipement routeur = new Equipement("R1", "Routeur", eth0R1);
        Equipement pcClient = new Equipement("PC-01", "Poste client", wlan0C1);
        Equipement monSwitch = new Equipement("SW-01", "Switch", interfaceSansIP); 
        Equipement monAP = new Equipement("AP-Wifi", "Point d'accès WiFi", new InterfaceReseau("wlan0", new AdresseIP("10.0.0.1")));  // --- Affichage final ---
        lan1.afficher();
        lan2.afficher();
        System.out.println("\n--- Détails équipements ---");
        routeur.afficher();
        System.out.println();
        pcClient.afficher();
        System.out.println();
        monSwitch.afficher();
        System.out.println();
        monAP.afficher();
    }

}
