// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: Miseravel (herda Pessoa)
// =============================================
public class Miseravel extends Pessoa {

    public Miseravel(String nome, int idade) {
        super(nome, idade);
    }

    // "+" no UML = public
    public void mendiga() {
        System.out.println(getNome() + " está pedindo ajuda nas ruas.");
    }
}
