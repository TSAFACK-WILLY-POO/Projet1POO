Questions de compréhension (TP10)

1.Pourquoi le TP10 représente-t-il une application plus complète que les TPs précédents ?

Le TP10 est un projet intégrateur qui assemble toutes les fonctionnalités développées séparément auparavant (calculs, VLSM, VLANs, validations, recommandations et persistance) en une seule application cohérente et interactive.

2.Quel est le rôle de la classe ApplicationIPPlanManager ?

Elle joue le rôle d'orchestrateur. Elle coordonne le flux complet de l'application en faisant le lien entre la saisie utilisateur, les moteurs de calcul, la validation et la sauvegarde des résultats.

3.Pourquoi la classe Main doit-elle rester courte ?

Son seul rôle est de démarrer l'application. En gardant le Main court, on respecte les bonnes pratiques de programmation qui consistent à ne pas placer la logique métier dans le point d'entrée du programme.

4.Pourquoi est-il important de séparer les packages model, service, repository, exception, console et main ?

Cette séparation permet d'organiser le projet comme un logiciel professionnel. Chaque package a une responsabilité claire (données, traitements, stockage, erreurs, interface), ce qui facilite la maintenance et l'évolution du code.

5.Pourquoi la saisie utilisateur est-elle placée dans ConsoleService ?

Cela permet de centraliser toutes les interactions avec le clavier (via Scanner) et de gérer proprement les erreurs de saisie (comme les NumberFormatException) sans polluer la logique de calcul de l'application.

6.Pourquoi faut-il valider l’adresse réseau avant de générer le plan VLSM ?

Pour éviter que le programme ne réalise des calculs sur une base erronée. Une adresse IP invalide dès le départ rendrait tout le plan d'adressage faux et inutilisable techniquement.

7.Pourquoi le moteur de recommandations est-il exécuté après la génération des VLANs ?

Parce que les règles de recommandation (comme la taille des VLANs ou les services spécifiques) ont besoin d'analyser les résultats finaux du plan et des VLANs créés pour être pertinentes.

8.Pourquoi la sauvegarde des résultats rend-elle l’application réellement exploitable ?

Dans un contexte réel, les données ne doivent pas disparaître à la fermeture du programme. La sauvegarde permet à l'administrateur de conserver, partager ou réutiliser le plan d'adressage plus tard.

9.Pourquoi le rapport technique est-il important dans un contexte professionnel ?

Il sert de documentation officielle. Il présente les décisions techniques de manière lisible pour un humain (enseignant ou collègue), contrairement aux fichiers CSV qui sont plutôt destinés à l'importation logicielle.

10.Quelles améliorations pourraient être ajoutées à IPPlan-Manager dans une version future ?

On pourrait envisager l'ajout d'une interface graphique (GUI), la connexion à une base de données SQL, la gestion de l'IPv6, ou encore l'exportation automatique vers des configurations d'équipements réseaux (Cisco/Juniper).