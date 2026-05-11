TP2 - Encapsulation

Objectif
Introduction de l’encapsulation et des validations dans un contexte de gestion d'adressage IP.
Notions étudiées
- private : Restriction de l'accès aux données.
- getters : Lecture sécurisée des attributs.
- setters : Modification contrôlée des attributs.
- validation : Vérification de la cohérence des données (ex: masque CIDR, format IP).
- this : Référence à l'instance courante de l'objet.

Tests réalisés
- Tentative d'instanciation avec des valeurs null ou vides pour les noms et adresses.
- Test de valeurs hors limites pour le masque CIDR (ex: 55).
- Vérification du comportement par défaut lors d'une saisie invalide (ex: attribution de 0.0.0.0).
- Test de la nouvelle méthode est AdresseLocale() sur des réseaux 192.x.x.x et autres.

Difficultés rencontrées
- Gestion des cas `null` pour éviter les erreurs de type NullPointerException.
- Organisation de la cascade d'appels entre les méthodes afficher() des différentes classes.

Réponses aux questions

1. Pourquoi utilise-t-on private dans les classes ?
   Pour appliquer le principe d'encapsulation. Cela empêche l'accès direct aux données depuis l'extérieur de la classe, protégeant ainsi l'intégrité de l'objet.

2. Quelle différence existe entre un attribut public et un attribut privé ?
   Un attribut `public` est accessible et modifiable par n'importe quelle autre classe. Un attribut private n'est accessible que par les méthodes de la classe où il est défini.

3. Pourquoi utilise-t-on des getters et setters ?
   Les getters permettent de lire la valeur d'un attribut privé. Les setters permettent de modifier cette valeur tout en y intégrant des règles de contrôle et de validation.

4. Pourquoi les validations sont-elles importantes dans un logiciel réseau ?
   Une donnée erronée (comme une IP mal formée ou un masque impossible) peut entraîner des pannes critiques, des erreurs de routage ou des vulnérabilités logicielles.

5. Quel est le rôle du mot-clé this ?
   this désigne l'instance actuelle de la classe. Il permet notamment de lever l'ambiguïté lorsqu'un paramètre de méthode porte le même nom qu'un attribut de classe.

6. Pourquoi le constructeur appelle-t-il les setters ?
   Pour garantir que les règles de validation définies dans les setters s'appliquent dès la création de l'objet, évitant ainsi de créer des objets avec des données initiales invalides.

7. Pourquoi la validation du masque CIDR est-elle importante ?
   Un masque IPv4 est techniquement limité à une plage de 0 à 32. Toute valeur en dehors de cet intervalle est mathématiquement et techniquement incorrecte pour le protocole IP.

8. Pourquoi l’encapsulation améliore-t-elle la sécurité logicielle ?
   Elle empêche toute modification accidentelle ou malveillante des variables internes et force l'utilisation de méthodes sécurisées qui valident chaque changement d'état.
