INSERT INTO Feedback(id, idAluno, idAula, nota, comentario, urgente, dataFeedback)
VALUES (nextval('Feedback_SEQ'), 'aluno123', 'aula456', 3, 'A explicação do professor foi confusa.', true, '2025-10-28 10:00:00');

INSERT INTO Feedback(id, idAluno, idAula, nota, comentario, urgente, dataFeedback)
VALUES (nextval('Feedback_SEQ'), 'aluno789', 'aula456', 9, 'Gostei muito, aula bem prática.', false, '2025-10-28 11:30:00');

INSERT INTO Feedback(id, idAluno, idAula, nota, comentario, urgente, dataFeedback)
VALUES (nextval('Feedback_SEQ'), 'aluno123', 'aula789', 7, 'Bom conteúdo, mas poderia ter mais exemplos.', false, '2025-10-29 14:00:00');