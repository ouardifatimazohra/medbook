# MedBook

API REST de gestion de rendez-vous médicaux, avec une chaîne CI/CD complète.

## Règles Git

- `main` : production. `develop` : intégration.
- Une branche par ticket Jira : `feature/MED-xx-description` ou `fix/MED-xx-description`.
- Toute modification passe par une Pull Request vers `develop`, relue par un autre membre.
- Commits au format Conventional Commits : `feat:`, `fix:`, `test:`, `ci:`, `docs:`, `chore:`.
- Aucun mot de passe, clé API ou fichier `.env` dans le dépôt.