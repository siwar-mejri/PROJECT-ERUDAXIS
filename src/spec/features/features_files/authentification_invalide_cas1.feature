@authentification_invalide_cas1
Feature: s authentifier avec un email non valide et un mot de passe valide
En tant qu utilisteur je veux accéder à https://staging.erudaxis.com/ et me connecter avec un email "invalide" et un mot de passe valides afin de m accéder a la page d accueill de l app ERUDAXIS
Scenario: s authentifier avec un email non valide et un mot de passe valide

Given je me connecte a l application erudaxis
When saisir un email non valide "siouar@gmail.it"
When je saisi le password "Siwar@2026?"
When cliquer sur le bouton connecter
Then un message informatif s affiche "les informations d'identification invalides"