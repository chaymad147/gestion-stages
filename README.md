# Gestion des stages et du suivi des étudiants (Mini-projet Spring Boot — IIT)

Application modulaire de gestion des stages universitaires développée avec **Spring Boot**, **Spring MVC**, **Spring Data JPA** et **Thymeleaf (SSR)**, préparée pour l'intégration **API REST / CSR** et **Docker**.

## Architecture en couches

- `com.iit.gestionstages.entity` : Entités JPA (`Etudiant`, `Enseignant`, `Entreprise`, `Stage`, `ReunionSuivi`, `Observation`, `EtapeProgression`)
- `com.iit.gestionstages.repository` : Repositories Spring Data JPA
- `com.iit.gestionstages.service` : Couche métier
- `com.iit.gestionstages.controller.mvc` : Contrôleurs Spring MVC & vues Thymeleaf (**Étudiant 1 — SSR**)
- `com.iit.gestionstages.controller.rest` : *(À compléter par Étudiant 2 — API REST & DTO)*
- `com.iit.gestionstages.config` : Initialisation des données de démonstration (`DataInitializer`)

## Organisation Git collaborative (3 étudiants)

| Rôle | Branche | Responsabilité |
| --- | --- | --- |
| Socle commun | `main` | Structure Maven, entités JPA, repositories, services |
| Étudiant 1 | `feature/etudiant1-ssr-mvc` | Pages Thymeleaf, contrôleurs MVC, formulaires et navigation |
| Étudiant 2 | `feature/etudiant2-api-csr` | Contrôleurs REST, DTO et interface CSR |
| Étudiant 3 | `feature/etudiant3-metier-docker` | Docker, Docker Compose et tests de persistance |

## Lancement en local

```bash
mvn spring-boot:run
```

Accès à l'application :
- Interface web SSR : `http://localhost:8080`
- Console H2 : `http://localhost:8080/h2-console` (`jdbc:h2:mem:gestionstagesdb`, user: `sa`, password vide)

## Lier le dépôt local à GitHub

```bash
git remote add origin https://github.com/<votre-compte>/gestion-stages.git
git push -u origin main
git push -u origin feature/etudiant1-ssr-mvc
```
