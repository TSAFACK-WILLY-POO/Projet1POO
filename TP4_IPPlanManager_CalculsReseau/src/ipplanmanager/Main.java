package ipplanmanager; 
 
public class Main { 
 
    public static void main(String[] args) { 
        InfrastructureReseau infrastructure = new InfrastructureReseau("Infrastructure YFY"); 
        ReseauIP reseauAdmin = new ReseauIP("192.168.1.0",24,"Réseau Administration" ); 
 
        ReseauIP reseauTechnique = new ReseauIP( "172.16.0.0", 16, "Réseau Technique" ); 
        ReseauIP reseauWifi = new ReseauIP( "10.0.0.0", 8, "Réseau WiFi" ); 
 
        SousReseau admin =  new SousReseau( "ADMIN", reseauAdmin  ); 
        SousReseau tech = new SousReseau( "TECH", reseauTechnique ); 
        SousReseau wifi = new SousReseau( "WIFI", reseauWifi ); 
        infrastructure.ajouterSousReseau(admin); 
        infrastructure.ajouterSousReseau(tech); 
        infrastructure.ajouterSousReseau(wifi); 
        infrastructure.afficher(); 
        
        System.out.println("\n===== TESTS IP PRIVÉES =====");
        System.out.println("10.0.0.1 privé ? "+ CalculateurReseau.estReseauPrive("10.0.0.1"));
        System.out.println("172.20.10.5 privé ? "+ CalculateurReseau.estReseauPrive("172.20.10.5"));
        System.out.println("192.168.1.10 privé ? "+ CalculateurReseau.estReseauPrive("192.168.1.10"));
        System.out.println("8.8.8.8 privé ? " + CalculateurReseau.estReseauPrive("8.8.8.8"));
    } 
}