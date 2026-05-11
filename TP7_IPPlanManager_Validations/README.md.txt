Réponses aux questions de compréhension


1. Pourquoi les validations avancées sont-elles indispensables dans un outil IPAM ?

Un outil IPAM (IP Address Management) doit garantir l'intégrité du réseau. Sans validations avancées, un utilisateur pourrait créer des réseaux qui se chevauchent ou utiliser des IDs en double, ce qui provoquerait des pannes réelles (conflits d'IP, coupures de service) lors de la mise en place physique.

2. Quelle est la différence entre une erreur simple et une exception en Java ?

Une erreur simple (comme retourner `-1` ou `null`) peut être ignorée par le reste du programme, ce qui risque de propager des données fausses. Une exception force l'arrêt du flux normal : le programme est obligé de la gérer (via `try/catch`) ou de s'arrêter, ce qui sécurise l'exécution.

3. Pourquoi crée-t-on des exceptions personnalisées ?

Pour rendre le code plus lisible et précis. Au lieu d'avoir une erreur générique, une `ConflitVLANException` indique immédiatement à l'autre développeur (ou à l'utilisateur) la cause exacte du problème métier, facilitant ainsi la maintenance.

4. Quel est le rôle du bloc try/catch ?

try : Il contient le code "à risque" qui pourrait déclencher une erreur.
catch : Il sert de "filet de sécurité" qui attrape l'exception si elle survient, permettant d'afficher un message d'erreur propre au lieu de laisser l'application "planter" brutalement.

5. Pourquoi deux VLANs ne doivent-ils pas avoir le même identifiant dans une même infrastructure ?

L'ID de VLAN (compris entre 1 et 4094) est l'étiquette utilisée par les commutateurs (switches) pour séparer le trafic. Si deux services ont le même ID, leurs flux de données seront mélangés sur le même réseau logique, brisant ainsi toute la stratégie de sécurité et de segmentation.

6. Pourquoi deux sous-réseaux ne doivent-ils pas se chevaucher ?

Si deux plages d'adresses se chevauchent (overlap), une adresse IP pourrait appartenir à deux réseaux différents. Les routeurs ne sauraient plus vers quelle destination envoyer les paquets de données, créant des erreurs de routage critiques.

7. Pourquoi transforme-t-on les adresses IP en entiers pour comparer des plages réseau ?

Comparer des chaînes de caractères (ex: "192.168.1.0") est complexe et risqué. En transformant l'IP en un nombre entier de 32 bits, on peut utiliser des opérateurs mathématiques simples  pour vérifier instantanément si une plage d'adresses se trouve à l'intérieur d'une autre.

8. Pourquoi la classe ValidateurPlanAdressage doit-elle être séparée du moteur VLSM ?

C'est le principe de **Responsabilité Unique**. Le moteur est conçu pour créer un plan, tandis que le validateur est conçu pour vérifier. Cela permet de valider des plans provenant d'autres sources (saisie manuelle, import d'un fichier) sans avoir à relancer tout le moteur de calcul.