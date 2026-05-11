TP3 : Gestion des réseaux, sous-réseaux et collections d’objets dans IPPlanManager

1.	Qu’est-ce qu’une composition ? C’est une relation "possède un" (has-a) où un objet est composé d'autres objets. Si l'objet parent est détruit, les composants n'ont généralement plus de raison d'exister dans ce contexte (ex: une Infrastructure possède des Équipements).
2.	Pourquoi ArrayList ? Contrairement à un tableau classique [], l'ArrayList est dynamique. On peut ajouter ou supprimer des réseaux et équipements sans connaître leur nombre à l'avance.
3.	Variable simple vs Collection : Une variable simple stocke une seule valeur ou instance (un seul routeur). Une collection stocke un ensemble d'instances (une liste de 50 routeurs).
4.	Pourquoi plusieurs interfaces ? Un équipement réseau (comme un routeur ou un serveur multi-homed) doit souvent être connecté à différents réseaux ou VLANs simultanément pour router le trafic.
5.	Pourquoi plusieurs sous-réseaux ? Pour segmenter le trafic (sécurité), limiter les domaines de diffusion (performance) et organiser les services par département (Admin, WiFi, Tech).
6.	Rôle de la boucle for-each ? Elle permet de parcourir chaque élément d'une collection de manière simplifiée, sans avoir à gérer manuellement un index (i++).
7.	Importance d'InfrastructureReseau : Elle agit comme une "classe racine" ou un conteneur global qui centralise la gestion de tout le parc informatique.
8.	Collections en milieu professionnel : Elles sont indispensables car on traite rarement des données isolées. Les applications pro gèrent des milliers d'utilisateurs, de transactions ou de nœuds réseau qui évoluent constamment.
