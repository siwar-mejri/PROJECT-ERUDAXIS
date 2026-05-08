@authentification_invalide_cas2
Feature: s authentifier avec un email valide et un mot de passe invalide
En tant qu utilisteur je veux accéder à https://staging.erudaxis.com/ et me connecter avec un e-mail valide et un mot de passe "invalide" afin de m accéder a la page d accueill de l app ERUDAXIS
Scenario: s authentifier avec un email valide et un mot de passe invalide

Given je me connecte a l application erudaxis
When je saisi l email "siouarmejri@gmail.com"
When je saisi un password invalide "Siwar@2026?2"
When cliquer sur le bouton connecter
Then un message informatif s affiche "les informations d'identification invalides"