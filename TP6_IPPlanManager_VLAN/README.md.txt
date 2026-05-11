Réponses aux questions de compréhension

1.Importance des VLANs : Ils permettent de segmenter le trafic pour améliorer la sécurité et les performances en limitant les domaines de diffusion (broadcast).

2.Association VLAN/Sous-réseau : Pour que les équipements d'un VLAN communiquent, ils doivent appartenir à une plage d'adressage IP commune (couche 3) qui correspond à leur groupe logique (couche 2).

3.Sécurité : L'isolation empêche un utilisateur d'un VLAN (ex: WiFi Invité) d'accéder directement aux ressources d'un autre VLAN (ex: Serveurs) sans passer par un routeur ou un pare-feu.

4.Rôle de GestionnaireVLAN : C'est une classe de service qui centralise le stockage, la recherche et l'analyse de l'ensemble des VLANs d'une infrastructure.

5.Objet ResultatVLSM dans VLAN : C'est une composition/association. Cela permet au VLAN de connaître dynamiquement sa plage d'IP, son masque et sa capacité sans dupliquer le code.

6.Usage de ArrayList : C'est une structure flexible qui permet d'ajouter un nombre indéterminé de VLANs sans connaître la taille du réseau à l'avance.

7.Séparation des responsabilités : Cela rend le code plus facile à maintenir, à tester et à faire évoluer (Principe de Responsabilité Unique).

8.Aspect professionnel : L'application ne fait plus que des calculs isolés ; elle modélise désormais une infrastructure complète avec des règles métiers (normes IEEE, gestionnaires, segmentation).