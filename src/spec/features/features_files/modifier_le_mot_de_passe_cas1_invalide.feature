@modifier_le_mot_de_passe_cas_invalide
Feature: accéder au formulaire changer le mot de passe
En tant qu utilisateur je veux acceder a la rubrique mot de passe afin de modifier mon mot de passe
Scenario: accéder au formulaire changer le mot de passe
Given je me connecte a l application erudaxis
When je saisi l email "siouarmejri@gmail.com"
When je saisi le password "Siwar@2026!"
When cliquer sur le bouton connecter
When cliquer sur categorie lycee
When je suis sur la page d acceuil "lycee"
When cliquer sur l icone utilisateur
When cliquer sur le bouton Paramétres
When cliquer sur le bouton Mot De Passe
When saisir le Mot de passe actuel invalide "Siwar2026"
When saisir Nouveau Mot de passe valide "Siwar@2026!!"
When saisir Confirmer votre mot de passe "Siwar@2026!!"
When cliquer sur le boutton confirmer
Then un popup s affiche "Error"