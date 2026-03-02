# Simulateur de Bureau d'Aide

## Description
Application Java simple pour simuler un système de bureau d'aide (helpdesk). Ce projet permet de créer et gérer des tickets de support technique avec différents statuts et priorités.

## Auteur
- **Nom:** Mahad Mouhoumed
- **Numéro étudiant:** 2708767
- **Institution:** Collège La Cité

## Fonctionnalités
- ✅ Créer un ticket avec informations client
- ✅ Afficher tous les tickets
- ✅ Rechercher un ticket par ID
- ✅ Modifier le statut d'un ticket
- ✅ Supprimer un ticket
- ✅ Afficher les statistiques (total, ouverts, résolus, etc.)
- ✅ Horodatage automatique des tickets

## Technologies utilisées
- Java
- ArrayList pour le stockage des données
- SimpleDateFormat pour les dates
- Scanner pour l'entrée utilisateur

## Comment utiliser

### Compilation
```bash
javac SimulateurAide.java
```

### Exécution
```bash
java SimulateurAide
```

## Structure du code
- **SimulateurAide.java** - Classe principale avec le menu et les fonctions
- **Ticket** - Classe pour représenter un ticket d'aide

## Statuts disponibles
- Ouvert
- En cours
- Résolu
- Fermé

## Priorités disponibles
- Basse
- Moyenne
- Haute

## Exemple d'utilisation
1. Lancez le programme
2. Choisissez l'option 1 pour créer un ticket
3. Entrez les informations du client et du problème
4. Utilisez les autres options pour gérer les tickets

## Notes
Ce projet est conçu pour les débutants en programmation Java. Il utilise des structures de données simples (ArrayList) et n'utilise pas de base de données.
