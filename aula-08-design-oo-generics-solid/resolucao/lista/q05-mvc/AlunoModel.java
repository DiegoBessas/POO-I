// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 5).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== MODEL =====
class AlunoModel {
    private String nome;
    private String matricula;

    public AlunoModel(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    // Regra de negócio: validar dados
    public boolean isValido() {
        return nome != null && !nome.isBlank()
            && matricula != null && !matricula.isBlank();
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Matrícula: " + matricula;
    }
}
