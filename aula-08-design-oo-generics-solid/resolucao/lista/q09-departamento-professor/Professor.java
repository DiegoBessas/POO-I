// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 9).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Professor existe independentemente do Departamento — ciclo de vida autônomo
class Professor {
    private String nome;
    private String especialidade;

    public Professor(String nome, String especialidade) {
        this.nome         = nome;
        this.especialidade = especialidade;
    }

    public String getNome()          { return nome; }
    public String getEspecialidade() { return especialidade; }

    @Override
    public String toString() {
        return "Prof. " + nome + " (" + especialidade + ")";
    }
}
