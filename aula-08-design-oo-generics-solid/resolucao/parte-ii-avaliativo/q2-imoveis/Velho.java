// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 2).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: Velho (herda Imovel)
// =============================================
public class Velho extends Imovel {

    // Desconto aplicado por ser um imóvel antigo
    private double desconto;

    public Velho(String endereco, double preco, double desconto) {
        super(endereco, preco);
        this.desconto = desconto;
    }

    // Getter do desconto
    public double getDesconto() {
        return desconto;
    }

    // Imprime especificamente o valor do desconto
    public void imprimeDesconto() {
        System.out.printf("Desconto por imóvel antigo: R$%.2f%n", desconto);
    }

    // Preço final: base - desconto
    public double getPrecoFinal() {
        return preco - desconto;
    }

    @Override
    public void imprimeInfo() {
        System.out.printf("[IMÓVEL ANTIGO] %s | Preço base: R$%.2f | Desconto: R$%.2f | Preço final: R$%.2f%n",
            endereco, preco, desconto, getPrecoFinal());
    }
}
