// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: Pobre (herda Pessoa)
// =============================================
public class Pobre extends Pessoa {

    // O diagrama não mostra atributos adicionais em Pobre
    public Pobre(String nome, int idade) {
        super(nome, idade);
    }

    // "+" no UML = public
    public void trabalha() {
        System.out.println(getNome() + " precisa trabalhar duro para sobreviver.");
    }
}
