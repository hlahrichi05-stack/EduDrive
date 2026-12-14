# EduDrive Manager

## Lancer
- Backend (Java 21, Maven) : `cd backend && mvn test && mvn spring-boot:run`
- Mobile : `cd mobile && flutter create . --platforms=android && flutter run`

## Fait
Réservation transactionnelle (élève, moniteur, véhicule), solde, annulation 24 h, états d'une leçon, écran élève.

## Reste à faire (répartition proposée)
| Membre | Lot |
|---|---|
| Haitam | Sécurité : inscription, JWT, rôles, 2FA, audit ; PostgreSQL, Docker |
| Marouane Almimouni | Élève : livret, examens blancs, forfaits, notifications |
| Imad Taibi | Moniteur : planning, évaluation, GPS, incidents, hors-ligne, PDF |
| Yassine Arif | Secrétaire et admin : dossiers, flotte, dashboard, rapports |

Ensemble : Swagger, Postman, tests de concurrence, UML, données de démo, vidéo, soutenance.
