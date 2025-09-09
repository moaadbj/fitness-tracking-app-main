# Question 1
Il y a 19 branches avec du code non mergé ! Pourquoi tout ce travail n'a pas été utilisé ? 
Certains membres de votre groupe ont très peu commités. Pourquoi ? 

# Question 2
Que pensez-vous de ulb.views.Profile.ProfileMenuViewController#addProfileVbox au niveau de l'exception ?
De plus, quel est le problème possible de renvoyer un IllegalArgumentException, dans ulb.models.Muscle.Muscle#setName par exemple ?

# Question 3
Quel est le problème potentiel de la méthode setMuscles() dans la classe Muscle ? Proposez deux manières différentes de résoudre ce problème.

# Question 4
Les contrôleurs manipulent les DAO et les modèles (comme ulb.controllers.Exercise.ExerciseCreationController#saveExerciseClicked). Que pourrait-on faire pour mieux répartir les responsabilités ?

# Question 5
Vous testez de nombreuses méthodes de la base de données.
Expliquez en quoi vos tests relatifs à la base de données sont pertinents et ce qu'ils vérifient.

# Question 6
Au cours du projet, vous avez eu différents rôles (scrum master, ...). Expliquez en quelques mots les différents rôles et leurs responsabilités.
En quoi est-ce différent de la méthodologie vue au cours ?
Quels ont été les impacts positifs et négatifs de votre approche ?

# Question 7
À quoi sert la classe FXMLStrings ?
Décrivez brièvement deux alternatives qui se passent de cette classe, et comparez leurs avantages et inconvénients par rapport à votre méthode.

# Question 8
Jetez un œil à vos DAOs (par exemple l'interface ProfileDAO).
Quelles sont les limites de l'abstraction que vous faites de la couche de persistence ? Quels problèmes cela peut-il entraîner à plus long terme ?

# Question 9
Jetez un œil à la classe ProfileSignUpViewController, dans le package « views ». Justifiez la présence de la méthode « checkAllFields » dans la couche « vue » et non dans la couche « contrôleurs ».
Ensuite, indépendamment de votre réponse au début de cette question, expliquez les avantages des exceptions par rapport à une valeur de retour dans ce cas-ci.

# Question 10
Vos listeners sont très directifs (comme ulb.controllers.Exercise.ExerciseCreationController.ExerciseCreationListener#addExercise par exemple). Pourquoi n'est-ce pas une bonne idée ici et qu'il serait peut-être mieux de nommer cela "onAddExerciceAsked" par exemple ?

