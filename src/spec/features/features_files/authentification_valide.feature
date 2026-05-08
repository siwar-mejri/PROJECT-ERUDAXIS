@authentification_valide
Feature: s authentifier avec des donnees valides

En tant qu utilisteur je veux acceder a l application et me connecter afin de m acceder a la page d accueill de l app erudaxis
Scenario: s authentifier avec des donnees valides
Given je me connecte a l application erudaxis
When je saisi l email "siouarmejri@gmail.com"
When je saisi le password "Siwar@2026??"
When cliquer sur le bouton connecter
When cliquer sur categorie lycee
Then je suis sur la page d acceuil "lycee"