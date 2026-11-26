## quels sont les fichier a modifier si on met -10% de la note par jour de retard entamé, avec un plafond de −50 %.
- Bonjour ! Le calcul de la note est réparti à trois endroits :

- SubmissionController.java : calcule et renvoie la note quand une soumission est notée.
- GradeReport.java : recalcule les notes du relevé étudiant et sa moyenne.
- CsvExport.java : calcule la note exportée en CSV.

Le repérage du retard se fait aussi dans SubmissionController.java. Pour appliquer la règle partout, il faudra calculer les jours entamés après l’échéance, puis réduire la note de 10 % par jour, avec une réduction plafonnée à 50 %. Il faudra harmoniser les trois calculs pour que la note envoyée, le relevé et l’export correspondent.
 
## appliquer les changement et ajouter 3 donee de meme note mais different submission pour tester.
-- Late-penalty examples: same raw points, submitted 1, 2, and 5 days after the deadline (15/01/2027)
INSERT INTO submission (id, exercise_id, student_id, content, submitted_at, raw_points, feedback, graded_at) VALUES (13, 4, 1, 'Exemple de rendu en retard', '2027-01-16 12:00:00', 16, 'Exemple : 1 jour de retard', '2027-01-21 09:00:00') ON CONFLICT (exercise_id, student_id) DO NOTHING;
INSERT INTO submission (id, exercise_id, student_id, content, submitted_at, raw_points, feedback, graded_at) VALUES (14, 4, 2, 'Exemple de rendu en retard', '2027-01-17 12:00:00', 16, 'Exemple : 2 jours de retard', '2027-01-21 09:05:00') ON CONFLICT (exercise_id, student_id) DO NOTHING;
INSERT INTO submission (id, exercise_id, student_id, content, submitted_at, raw_points, feedback, graded_at) VALUES (15, 4, 3, 'Exemple de rendu en retard', '2027-01-20 12:00:00', 16, 'Exemple : 5 jours de retard, plafond atteint', '2027-01-21 09:10:00') ON CONFLICT (exercise_id, student_id) DO NOTHING;

