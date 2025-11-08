const fetch = require("node-fetch");

exports.gerarRelatorioSemanal = async (req, res) => {
  const baseUrl = "https://fiap-477223.rj.r.appspot.com/feedback/relatorio";

  try {
    
    const media = await fetch(`${baseUrl}/media`).then(r => r.json());

    const comentario = await fetch(`${baseUrl}/recorrente`).then(r => r.text());

    const relatorio = `
📊 RELATÓRIO SEMANAL DE FEEDBACKS
-------------------------------------
Média geral das avaliações: ${media.toFixed(2)}
Comentário mais recorrente: ${comentario}
Data de geração: ${new Date().toLocaleString("pt-BR")}
-------------------------------------
`;

    console.log(relatorio);
    res.status(200).send("✅ Relatório semanal gerado com sucesso!");
  } catch (error) {
    console.error("❌ Erro ao gerar relatório:", error);
    res.status(500).send("Erro ao gerar relatório semanal.");
  }
};
