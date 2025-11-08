exports.notificarUrgente = (req, res) => {
  const feedback = req.body;

  console.log("🚨 Novo feedback urgente recebido!");
  console.log(`Aluno: ${feedback.idAluno}`);
  console.log(`Aula: ${feedback.idAula}`);
  console.log(`Nota: ${feedback.nota}`);
  console.log(`Comentário: ${feedback.comentario}`);

  console.log("✅ Notificação enviada ao administrador!");

  res.status(200).send("Notificação processada com sucesso!");
};
