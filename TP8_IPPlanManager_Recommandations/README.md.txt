Réponses aux questions de compréhension

1. Quel est le rôle d’un moteur de recommandations dans un outil IPAM ?

Son rôle est d'agir comme un assistant intelligent. Il ne se contente pas de vérifier si les calculs sont justes, il analyse si le plan respecte les bonnes pratiques de l'ingénierie réseau (sécurité, performance, évolutivité) pour aider l'administrateur à prendre de meilleures décisions.

2. Pourquoi utilise-t-on une interface pour les règles de recommandation ?

On utilise une interface pour définir un contrat commun. Cela garantit que toutes les règles, peu importe leur logique interne, posséderont la même méthode `analyser()`. Cela permet au moteur de manipuler n'importe quelle règle sans connaître ses détails.

3. Quelle est la différence entre une classe concrète et une interface ?


Une classe concrète contient du code, des attributs et la logique d'implémentation (elle "fait" les choses).
Une interface est un plan ou un contrat. Elle définit "ce qui" doit être fait (les signatures des méthodes) mais pas "comment" le faire. Elle ne peut pas être instanciée seule.

4. Pourquoi la méthode analyser() peut-elle retourner null ?

Elle retourne `null` lorsqu'une règle spécifique ne s'applique pas au VLAN analysé. Par exemple, la règle `RecommandationWifi` retournera `null` si elle analyse un VLAN nommé "SERVEURS". Cela indique au moteur qu'il n'y a aucun conseil à générer pour ce cas précis.

5. Pourquoi le moteur de recommandations illustre-t-il le polymorphisme ?

Parce que le moteur manipule une liste d'objets de type `RegleRecommandation`, mais au moment de l'exécution, c'est la version spécifique de la méthode `analyser()` (celle du WiFi, celle des Serveurs, etc.) qui est appelée. Un même appel de méthode produit des comportements différents selon l'objet réel.

6. Pourquoi est-il préférable de créer une classe par règle au lieu de mettre tous les tests dans Main ?

C'est le principe de Responsabilité Unique. Cela rend le code plus propre, plus facile à tester et surtout extensible. Si on veut ajouter une 10ème règle, on crée juste une nouvelle classe sans risquer de casser ou de surcharger le code existant dans le `Main`.

7. Pourquoi un VLAN WiFi invité doit-il être isolé des réseaux internes ?

Pour la sécurité. Les utilisateurs du WiFi invité sont souvent inconnus ou possèdent des appareils non sécurisés. En les isolant, on empêche qu'un attaquant ou un virus ne se propage depuis le WiFi vers les serveurs de l'entreprise ou la base de données de l'administration.

8. Pourquoi les VLANs de grande taille doivent-ils être surveillés ?

À cause du trafic de broadcast (diffusion). Plus un VLAN est grand, plus il y a de messages de diffusion envoyés à tout le monde (ARP, requêtes DHCP). Trop de broadcast peut saturer la bande passante et ralentir les performances de tous les équipements du réseau.

