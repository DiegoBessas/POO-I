// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// CLASSE BASE: Pessoa (conforme diagrama UML)
// =============================================
public class Pessoa {

    // "-" no UML = private
    private String nome;
    private int    idade;

    // Construtor público conforme o diagrama
    public Pessoa(String nome, int idade) {
        this.nome  = nome;
        this.idade = idade;
    }

    // Getters — necessários porque os atributos são privados
    public String getNome()  { return nome; }
    public int    getIdade() { return idade; }

    @Override
    public String toString() {
        return nome + " (" + idade + " anos)";
    }
}
