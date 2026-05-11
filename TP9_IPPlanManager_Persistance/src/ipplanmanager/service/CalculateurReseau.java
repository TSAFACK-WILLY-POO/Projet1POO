package ipplanmanager.service;
import ipplanmanager.exception.AdresseIPInvalideException;
public class CalculateurReseau {
    public static int calculerNombreHotes(int cidr) {
        if (cidr < 0 || cidr > 32) return 0;
        int bitsHotes = 32 - cidr;
        if (bitsHotes == 0) return 1;
        return (int) Math.pow(2, bitsHotes) - 2;
    }

    public static int calculerCidrPourHotes(int nombreHotes) {
        for (int cidr = 32; cidr >= 0; cidr--) {
            if (calculerNombreHotes(cidr) >= nombreHotes) return cidr;
        }
        return -1;
    }

    public static String obtenirMasqueDecimal(int cidr) {
        int masque = 0xffffffff << (32 - cidr);
        return ((masque >>> 24) & 255) + "." + ((masque >>> 16) & 255) + "." + 
               ((masque >>> 8) & 255) + "." + (masque & 255);
    }

    public static int convertirIpEnEntier(String ip) {
        String[] parties = ip.split("\\.");
        int resultat = 0;
        for (int i = 0; i < 4; i++) resultat = resultat * 256 + Integer.parseInt(parties[i]);
        return resultat;
    }

    public static String convertirEntierEnIp(int valeur) {
        return ((valeur >>> 24) & 255) + "." + ((valeur >>> 16) & 255) + "." + 
               ((valeur >>> 8) & 255) + "." + (valeur & 255);
    }

    public static int calculerTailleBloc(int cidr) {
        return (int) Math.pow(2, 32 - cidr);
    }

    // Nouvelles méthodes demandées (Section 16)
    public static String calculerPremiereAdresseUtilisable(String adresseReseau) {
        int ip = convertirIpEnEntier(adresseReseau);
        return convertirEntierEnIp(ip + 1);
    }

    public static String calculerDerniereAdresseUtilisable(String adresseReseau, int cidr) {
        int ip = convertirIpEnEntier(adresseReseau);
        int taille = calculerTailleBloc(cidr);
        return convertirEntierEnIp(ip + taille - 2); // Broadcast - 1
    }
     public static String obtenirClasseReseau(String adresseIP) { 
        String[] parties = adresseIP.split("\\."); 
        int premierOctet = Integer.parseInt(parties[0]); 
        if (premierOctet >= 1 && premierOctet <= 126) { 
            return "Classe A"; 
        } 
        if (premierOctet >= 128 && premierOctet <= 191) { 
            return "Classe B"; 
        } 
        if (premierOctet >= 192 && premierOctet <= 223) { 
            return "Classe C"; 

        } 
            return "Classe inconnue"; 
    } 
      public static boolean estReseauPrive(String adresseIP) {

    String[] parties = adresseIP.split("\\.");
    int o1 = Integer.parseInt(parties[0]);
    int o2 = Integer.parseInt(parties[1]);

    // 10.0.0.0/8
    if (o1 == 10) {
        return true;
    }

    // 172.16.0.0 à 172.31.0.0
    if (o1 == 172 && o2 >= 16 && o2 <= 31) {
        return true;
    }

    // 192.168.0.0/16
    if (o1 == 192 && o2 == 168) {
        return true;
    }

    return false;
}
      public static boolean estAdresseIPValide(String ip) { 
    if (ip == null || ip.isEmpty()) { 
        return false; 
    } 
    String[] parties = ip.split("\\."); 
    if (parties.length != 4) { 
        return false; 
    } 
    for (String partie : parties) { 
        try { 
            int valeur = Integer.parseInt(partie); 
            if (valeur < 0 || valeur > 255) { 
                return false; 
            } 
        } catch (NumberFormatException e) { 
            return false; 
        } 
    } 
    return true; 
} 
 
public static void verifierAdresseIP(String ip) throws 
AdresseIPInvalideException { 
    if (!estAdresseIPValide(ip)) { 
        throw new AdresseIPInvalideException("Adresse IP invalide : " + 
ip); 
    } 
} 
public static int calculerAdresseFin(String adresseReseau, int cidr) { 
int debut = convertirIpEnEntier(adresseReseau); 
int tailleBloc = calculerTailleBloc(cidr); 
return debut + tailleBloc - 1; 
} 
public static boolean reseauxSeChevauchent(String adresse1, int cidr1, 
String adresse2, int cidr2) { 
int debut1 = convertirIpEnEntier(adresse1); 
int fin1 = calculerAdresseFin(adresse1, cidr1); 
int debut2 = convertirIpEnEntier(adresse2); 
int fin2 = calculerAdresseFin(adresse2, cidr2); 
return debut1 <= fin2 && debut2 <= fin1; 
} 
}