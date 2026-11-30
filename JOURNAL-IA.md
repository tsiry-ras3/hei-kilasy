# Résumé de la conversation

## Pénalité de retard

- La note sur 20 perd 10 % de sa valeur initiale par jour calendaire commencé après l’échéance, avec une réduction maximale de 50 % (atteinte après cinq jours).
- Le calcul commun est dans `src/main/java/hei/school/GradeCalculator.java`.
- `SubmissionController.java`, `GradeReport.java` et `CsvExport.java` utilisent ce calcul pour garder les notes cohérentes.
- La règle a été décrite dans le README.

Exemple pour 16 points sur 20 :

| Retard | Note |
| ---: | ---: |
| 1 jour | 14,4/20 |
| 2 jours | 12,8/20 |
| 5 jours ou plus | 8,0/20 |

Trois soumissions de démonstration avec ces délais ont été ajoutées dans `src/main/resources/data.sql` pour l’exercice 4 (échéance au 15 janvier 2027), avec 16 points chacune.

## Notification SMS simulée

- `SmsSender.java` définit l’interface du fournisseur SMS ; `SimulatedSmsSender.java` écrit le message dans les logs.
- Après l’envoi de l’email, `SubmissionController.java` tente l’envoi du SMS au numéro de profil. Une exception SMS est interceptée afin de ne pas annuler la publication de la note.
- Le mode de panne peut être activé avec `--kilasy.sms.simulate-failure=true`.
- Le test `SubmissionControllerTest.java` simule une panne SMS et vérifie que la note 14,4/20 est quand même renvoyée et que l’email part.
- `mvn test` a réussi : 1 test, aucune erreur ni échec.

## Démarrage local

- Le port 5432 est occupé par un PostgreSQL local, PID 832, lancé sous l’utilisateur système `postgres`.
- Docker n’a pas pu publier son PostgreSQL sur ce port ; l’application s’est ensuite connectée au PostgreSQL local et a échoué à cause du mot de passe.
- La configuration du projet est laissée sur le port 5432 (`compose.yaml` et `application.properties`). L’arrêt direct du processus a été refusé par les permissions.
- Pour libérer le port, il a été conseillé d’exécuter `sudo systemctl stop postgresql`, puis `docker compose up -d` et `mvn spring-boot:run`. Le démarrage après cet arrêt reste à vérifier.
