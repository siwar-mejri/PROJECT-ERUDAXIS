@ajouter_un_nouveau_projet_valide
Feature: ajouter un nouveau projet cas valide
En tant qu utilisateur je veux cliquer sur le boutton Ajouter projet et remplire le formulaire afin d ajouter un nouveau projet
Scenario: ajouter un nouveau projet cas valide
Given je me connecte a l application erudaxis
When je saisi l email "siouarmejri@gmail.com"
When je saisi le password "Siwar@2026!"
When cliquer sur le bouton connecter
When cliquer sur categorie lycee
When je suis sur la page d acceuil "lycee"
When cliquer sur la rubrique gestion de projet
When cliquer sur le bouton AJOUTER PROJET
When saisir le titre de projet "Master en ingénierie des systèmes d information"
When selectionner collaborateurs "siouarmejri@gmail.com"
When selectionner Responsable "siouarmejri@gmail.com"
When saisir le text dans Description "stage pfe"
When cliquer sur le button "Ajouter"
Then cliquer sur "ok" dans le pop up