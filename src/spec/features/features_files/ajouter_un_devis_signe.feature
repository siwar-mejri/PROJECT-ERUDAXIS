@ajouter_un_devis_signe
Feature: ajouter un nouveau devis signé
En tant qu utilisateur je veux cliquer sur nouveau devis afin d ajouter un nouveau devis signé a la liste
Scenario: ajouter un nouveau devis signé
Given je me connecte a l application erudaxis
When je saisi l email "siouarmejri@gmail.com"
When je saisi le password "Siwar@2026!"
When cliquer sur le bouton connecter
When cliquer sur categorie lycee
When je suis sur la page d acceuil "lycee"
When cliquer sur la rubrique Administration
When cliquer sur la rubrique Finances
When cliquer sur facturation
When cliquer sur devis
When cliquer sur le bouton "nouveau devis signé"
When saisir le destinataire "zzz yy, B2C"
When saisir Durée de validité en Jours "20 jours"
When selectionner le Devise "euro (€)"
When selectionner  TVA non applicable
When selectionner les Conditions de règlement "30 jours"
When selectionner "Intérêts de retard" 2 par mois
When selectionner la Modalité de paiement "comptant"
When selectionner Droit de timbre DT "66"
When selectionner Retenu à la source RS "1.5"
When selectionner État de devis "signé"
When selectionner type d article "Inscription"
When saisir la quantité "5"
When selectionner Prix HT "4000"
When saisir Réduction "1.5"
When saisir Remise générale en 1.2
When saisir le Texte d introduction visible sur le devis "zzzz"
When saisir Pied de page visible sur le devis "2"
When saisir Texte de conclusion visible sur le devis "bbbb"
When saisir Conditions générales de vente visible sur le devis "kkkk"
When saisir notes"hhhh"
When cliquer sur le bouton créer le devis
When un popup s affiche "Succès Ajouter devis réussie"
When cliquer sur "ok"
Then un document pdf s affiche avec tout les informations
