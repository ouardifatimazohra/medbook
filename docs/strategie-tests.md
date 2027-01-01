# Stratégie de tests

Aucune modification n'est fusionnée si un test échoue (principe Shift-Left).

| Niveau | Outils | Ce qui est vérifié | Exécution |
|---|---|---|---|
| Unitaire | JUnit 5, Mockito, AssertJ | Règles métier isolées | `mvnw test` |
| Intégration | SpringBootTest, MockMvc, Testcontainers | API, JPA et contraintes SQL | `mvnw verify` |
| End-to-end | Postman, Newman | Scénario complet de l'API | CI et après déploiement |
| Smoke | Newman, probes Kubernetes | Santé de l'application déployée | Après déploiement |

## Règles de l'équipe

- Un test unitaire se nomme `...Test.java` et n'utilise ni Spring ni base de données.
- Un test d'intégration se nomme `...IT.java` et hérite de `IntegrationTestBase`.
- Chaque test suit la structure Arrange, Act, Assert.
- Chaque règle métier est testée avec ses cas nominaux et ses cas limites.

## Choix techniques

- **PostgreSQL réel plutôt que H2** : les tests utilisent la même version de PostgreSQL que l'application, donc les mêmes contraintes.
- **Un seul conteneur partagé** : il démarre une fois pour tous les tests d'intégration.
- **Isolation** : la base est vidée avant chaque test.