# TODO — BackendMSPR (Spring Boot)

Étapes restantes pour la phase TPRE502, en complément du backend déjà livré (TPRE501).

---

## 1. Adaptation du modèle de données relationnel

- [ ] Créer l'entité `Recommendation` : stocker l'historique des recommandations générées par l'IA (type : nutrition ou sport, date, contenu, patientId)
- [ ] Créer l'entité `MealPlan` : plan de repas généré (liste de repas sur N jours, lien vers `Patient`)
- [ ] Créer l'entité `FoodPhotoAnalysis` : résultat d'analyse d'une photo (aliments détectés, calories, macros, API utilisée, score de confiance)
- [ ] Ajouter les migrations SQL correspondantes (ou scripts d'initialisation si on reste sur `ddl-auto=validate`)
- [ ] Documenter le schéma adapté (diagramme ERD) dans `/docs/schema.md`

---

## 2. Endpoints de liaison avec le microservice FastAPI

- [ ] Créer `RecommendationController` : `POST /api/recommendations/nutrition` → appel relay vers FastAPI
- [ ] Créer `RecommendationController` : `POST /api/recommendations/sport` → appel relay vers FastAPI
- [ ] Créer `RecommendationController` : `GET /api/recommendations/{patientId}` → historique stocké en base
- [ ] Gérer les erreurs et timeouts vers le microservice (circuit breaker ou fallback simple)
- [ ] Stocker en base chaque recommandation reçue du microservice pour historisation

---

## 3. Sécurité et configuration production

- [ ] Restreindre CORS : remplacer `allowedOrigins("*")` par la liste des origines autorisées (actuellement marqué `//à changer en prod` dans `BackendMsprApplication.java`)
- [ ] Ajouter validation des payloads entrants (`@Valid` + `@NotNull`) sur les nouveaux endpoints
- [ ] Configurer un profil Spring `prod` séparé avec les variables sensibles en variables d'environnement (DB, URL FastAPI)

---

## 4. Documentation

- [ ] Mettre à jour les annotations `@Operation` / `@Tag` Swagger sur les nouveaux controllers
- [ ] Vérifier que `/swagger-ui.html` expose bien les nouveaux endpoints après ajout
- [ ] Produire le document "modèle de données adapté" expliquant les ajouts par rapport au schéma TPRE501 (livrable obligatoire)

---

## 5. Tests

- [ ] Écrire des tests d'intégration pour les nouveaux endpoints `RecommendationController`
- [ ] Mocker le client HTTP vers FastAPI dans les tests (éviter les appels réseau réels)
- [ ] Vérifier que les tests existants (`BackendMsprApplicationTests`) passent toujours après les ajouts de schéma
