# TDD — Test-Driven Development

## Présentation

Ce projet Java est consacré à la pratique du **TDD (Test-Driven Development)** à travers un mini-CRM bancaire. L'objectif est d'apprendre à développer des fonctionnalités en partant des tests, plutôt que d'écrire le code métier en premier.

## Méthode de travail

Chaque fonctionnalité suit le cycle **RED → GREEN → REFACTOR** :

1. **RED** : écrire un test décrivant un comportement attendu et constater son échec.
2. **GREEN** : écrire le minimum de code nécessaire pour faire réussir le test.
3. **REFACTOR** : améliorer la structure du code sans modifier son comportement, en conservant tous les tests au vert.

## Fonctionnalités développées

- **Renommage d'un dossier** : mise à jour du titre et vérification de la sauvegarde.
- **Validation métier** : refus des titres invalides, dossiers inexistants ou clôturés.
- **Clôture d'un dossier** : changement de statut, refus d'une double clôture et enregistrement de la date.
- **Enregistrement d'une interaction client** : création, sauvegarde et récupération de l'identifiant généré.
- **Contrôle des données** : refus d'un contenu vide et d'un identifiant client invalide.

## Technologies et pratiques

- **Java** et **JUnit 5** : tests unitaires et tests paramétrés.
- **Mockito** : simulation des repositories avec `@Mock`, `when()` et `verify()`.
- **`ArgumentCaptor`** : vérification des objets transmis à la sauvegarde.
- **`Clock.fixed()`** : tests reproductibles pour les dates.
- **Refactoring** : extraction de validations dans des méthodes privées.

## Lancer les tests

À la racine du projet, avec Maven :

```bash
./mvnw test
```

Sous Windows :

```powershell
.\mvnw.cmd test
```

## Objectif pédagogique

**Transformer chaque règle métier en test exécutable**, avancer par petites étapes et construire un code simple, fiable et facile à faire évoluer.
