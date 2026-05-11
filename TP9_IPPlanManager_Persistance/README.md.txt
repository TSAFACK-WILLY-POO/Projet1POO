Questions de compréhension

1.Qu’est-ce que la persistance des données ?

C'est la capacité d'une application à sauvegarder ses données sur un support durable (disque dur, clé USB, base de données) afin qu'elles ne soient pas effacées quand on ferme le programme ou qu'on éteint l'ordinateur.

2.Pourquoi une application professionnelle doit-elle sauvegarder ses résultats ?

Pour permettre l'exploitation des données plus tard, le partage avec d'autres services, ou la reprise d'un travail en cours sans avoir à tout ressaisir manuellement.

3.Quelle est la différence entre un fichier CSV et un rapport texte ?

Le CSV est un format structuré destiné à être lu par des machines ou des logiciels (comme Excel). Le rapport texte est un document mis en forme pour être lu et compris facilement par un être humain (un administrateur réseau).

4.Pourquoi a-t-on créé un package repository ?

Pour isoler tout le code qui s'occupe de l'accès aux données (lecture/écriture de fichiers). Si demain on veut utiliser une base de données au lieu de fichiers, on ne modifiera que ce package.

5.Pourquoi a-t-on créé un package service ?

Pour regrouper la "logique métier" (les calculs VLSM, les règles de recommandation). C'est le cerveau de l'application, séparé du stockage et du démarrage.

6.Pourquoi ne faut-il pas écrire tout le code dans la classe Main ?

Cela rendrait le code illisible, difficile à tester et impossible à maintenir. Une bonne application doit diviser les tâches (principe de responsabilité unique).

7.Pourquoi le fichier besoins.csv rend-il l’application plus flexible ?

Parce qu'on peut changer les besoins du réseau (ajouter des hôtes ou des départements) simplement en modifiant le fichier texte, sans avoir besoin de modifier le code Java ni de recompiler le projet.

8.Pourquoi la séparation en packages améliore-t-elle la maintenabilité du projet ?

Elle permet de trouver rapidement une erreur (si le fichier ne s'écrit pas, on va dans repository ; si le calcul est faux, on va dans service). Cela facilite aussi le travail en équipe.