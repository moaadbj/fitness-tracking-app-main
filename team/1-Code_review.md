[mardi 09:16] MOLINGHEN Yannick

# Points et commentaires sur l'itération 1

Bonjour à tou·te·s, voici vos points et nos (client & coach) commentaires concernant votre première itération.

## Orienté objet 6.5/10

- gestion des exceptions: quasiment aucune à ce stade

- polymorphisme, interface, héritage: rien à dire actuellement

- responsabilité des classes (coach)

  - Certaines classes posent de vrais problèmes de design parce qu'elles mélangent de nombreuses choses. La classe `Profile` est un bon exemple:

    - la méthode `setMaxPushUps(Object pushUps)` prend un `Object` en paramètre, alors que ça devrait clairement être un `int`.

    - La classe devrait représenter un profil, mais définit un certain nombre d'`enum`s dont on ne comprend pas ce qu'ils font là. On dirait que ce sont des types d'exercices, et que ce sont des exercices par défaut présents dans une base de données ?

  - Il n'est pas encore clair dans votre projet comment la communication avec la base de données va se faire. Les Data Access Objects (DAO) sont une approche classique efficace en Java.

- généricité: rien à dire actuellement

- design pattern (coach):

  - MVC. Très bonne utilisation d'interfaces pour les contrôleurs de vue. La découpe MVC semble très bonne.

## X.P. 6/10

- gestion du temps:

  - Très mauvaise gestion, seulement une tâche a été finie, vous avez dû vite remarquer que vous manquiez de temps, vous auriez dû alors prioriser de finir le plus d'histoires possibles plutôt que de commencer plein d'histoires et de ne pas les finir.

- relation avec le client:

  - Très bonne, vous m'avez prévenu à l'avance que vous alliez avoir des problèmes de temps, les réunions se déroulent relativement bien

- gestion de groupe: rien à signaler pour le moment

- préparation des réunions:

  - Manque de préparation pour les réunions, vous étiez au courant de la démonstration et pourtant n'étiez pas bien préparés pour celle-ci

- réévaluation des histoires:

  - Très bien réévaluation de toutes les histoires finies et non finies.

- TDD (coverage, pertinence, test unitaire, edge cases) (coach):

  - Attention: certains tests sont vides !

  - Le nombre de tests un peu en dessous de ce qui est attendu à ce stade de l'application. Les tests actuels sotn pertinents.

## Avis général 5.5/10

- conventions de nommage: (coach)

  - les constantes doivent s'écrire en majuscules

  - Soyez cohérents (entre différentes classes) dans votre utilisation de `this`. Soit vous le spécifiez tout le temps (comme `self` en Python qui est obligatoire, je vous le conseille), soit vous ne le spécifiez pas.

- Equilibre des commits (coach):

  - Actuellement, les commits sont relativement équilibrés entre les différents membres du groupe. Attention cependant aux membres qui n'ont encore aucun commit à leur actif. Il est indispensable que leur contrinution augmente d'ici la fin de la deuxième itération sous peine de se faire pénaliser, voire exclure du projet.

- Style de code: (coach)

  - Veillez à n'initialiser vos attributs qu'une seule fois, de préférence dans le constructeur (exemple: `Profile`). En initialisant des attributs de classe à plusieurs endroits (à la déclaration de l'attribut et dans le constructeur), il est beaucoup plus difficile de savoir quel est l'état initial d'une instance.

  - Il y a de nombreux attributs inutilisés. Supprimez-les.

  - `Profile::setDefaultList` qu'est-ce que c'est que cette méthode ? Même en relisant plusieurs fois, je n'en comprends pas le but. Il y a clairement du refactoring à faire.

- avis du client

  - Il y a eu un gros problème au niveau des premières estimations de poids qui vous pénalise, la démo manquait de préparation, vous ne saviez même pas qui allait la faire, sinon le reste se passe bien, l'application est esthétiquement plaisante.

**Total pondéré 12/20**
