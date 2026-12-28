// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: Rica (herda Pessoa)
// =============================================
public class Rica extends Pessoa {

    // "-" no UML = private
    private double dinheiro;

    public Rica(String nome, int idade, double dinheiro) {
        super(nome, idade);
        this.dinheiro = dinheiro;
    }

    public double getDinheiro() { return dinheiro; }

    // "+" no UML = public
    public void fazCompras() {
        System.out.printf("%s vai fazer compras com R$%.2f disponíveis.%n", getNome(), dinheiro);
    }
}
