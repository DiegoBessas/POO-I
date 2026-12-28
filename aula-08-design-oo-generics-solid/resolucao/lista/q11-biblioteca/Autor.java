// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 11).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== AUTOR (entidade independente — agregado ao Livro) =====
class Autor {
    private String nome;
    private String nacionalidade;

    public Autor(String nome, String nacionalidade) {
        this.nome         = nome;
        this.nacionalidade = nacionalidade;
    }

    public String getNome() { return nome; }

    @Override
    public String toString() {
        return nome + " (" + nacionalidade + ")";
    }
}
