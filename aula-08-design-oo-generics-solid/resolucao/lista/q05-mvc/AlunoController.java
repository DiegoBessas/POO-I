// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 5).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== CONTROLLER =====
class AlunoController {
    private AlunoView view;

    public AlunoController(AlunoView view) {
        this.view = view;
        // O controller registra os listeners na View
        this.view.btnCadastrar.addActionListener(e -> cadastrar());
    }

    private void cadastrar() {
        // Controller lê a View, cria o Model, valida e devolve feedback
        AlunoModel aluno = new AlunoModel(view.getNome(), view.getMatricula());
        if (aluno.isValido()) {
            view.setMensagem("Aluno cadastrado: " + aluno);
        } else {
            view.setMensagem("Erro: preencha todos os campos!");
        }
    }
}
