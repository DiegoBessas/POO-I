// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 2).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: Novo (herda Imovel)
// =============================================
public class Novo extends Imovel {

    // Adicional cobrado por ser um imóvel novo (ex: acabamento premium)
    private double adicional;

    public Novo(String endereco, double preco, double adicional) {
        super(endereco, preco);
        this.adicional = adicional;
    }

    // Getter do adicional
    public double getAdicional() {
        return adicional;
    }

    // Imprime especificamente o valor do adicional
    public void imprimeAdicional() {
        System.out.printf("Adicional por imóvel novo: R$%.2f%n", adicional);
    }

    // Preço final: base + adicional
    public double getPrecoFinal() {
        return preco + adicional;
    }

    @Override
    public void imprimeInfo() {
        System.out.printf("[IMÓVEL NOVO] %s | Preço base: R$%.2f | Adicional: R$%.2f | Preço final: R$%.2f%n",
            endereco, preco, adicional, getPrecoFinal());
    }
}
