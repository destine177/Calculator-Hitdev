Projet Calculatrice Android
============================

Professeur : Jeff Mathurin

Réalisé par :
-------------
Ing. Walter Dave Destiné
Alberno Lossie
Étudiants finissants en Sciences Informatiques
Université Saint François d’Assise d’Haïti

Description :
-------------
Cette application est une calculatrice Android simple développée dans le cadre du periode Intra. Elle intègre une interface amicale et permet de réaliser des opérations mathématiques simples avec un affichage fluide et lisible.

Répartition des tâches :
------------------------
- Walter Dave Destiné :
  • Développement de l’interface utilisateur (layout XML)
  • Intégration du support thème clair
  • Personnalisation des boutons (couleurs, formes, comportement)

- Alberno Lossie :
  • Logique de traitement des expressions mathématiques
  • Intégration du module externe exp4j pour l’évaluation
  • Gestion des erreurs et validations des entrées

Choix techniques :
------------------
Nous avons choisi d'utiliser la bibliothèque `exp4j` afin de faciliter l'évaluation des expressions mathématiques. Cela nous a permis d’éviter d’écrire un parseur un peu complexe et de nous concentrer sur la qualité de l’interface et l’expérience utilisateur.

Le calculateur supporte :
  - Les quatre opérations de base (+, −, ×, ÷)
  - Le pourcentage (%)
  - Les parenthèses équilibrées automatiquement
  - L'affichage du résultat tout en conservant la dernière opération affichée en haut

Défis rencontrés :
------------------
- La gestion de la couleur des boutons personnalisés :
  Malgré l'utilisation de `Button` classique et de fichiers `drawable`, certaines contraintes imposées par `MaterialComponents` ont forcé des ajustements (désactivation de `backgroundTint`, annulation du `stateListAnimator`, personnalisation complète via XML).

- La compatibilité avec le mode sombre :
  Il a fallu créer deux fichiers de thème (`themes.xml` et `themes-night.xml`) pour s'assurer que l'application reste lisible et élégante dans les deux modes.

- L’implémentation de la barre d’insertion clignotante :
  Le remplacement d’un `TextView` par un `EditText` désactivé a permis d’afficher le curseur, tout en empêchant l’édition directe par l’utilisateur.

Conclusion :
------------
Ce projet nous a permis de renforcer nos compétences en développement Android, en gestion d’UI dynamique, et en intégration de bibliothèques tierces. Nous sommes fiers d’avoir conçu une application stable, fonctionnelle et ergonomique.

