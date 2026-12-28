// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 2).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// CLASSE BASE: Imovel
// =============================================
public class Imovel {

    protected String endereco;
    protected double preco;

    public Imovel(String endereco, double preco) {
        this.endereco = endereco;
        this.preco    = preco;
    }

    public String getEndereco() { return endereco; }
    public double getPreco()    { return preco; }

    public void imprimeInfo() {
        System.out.printf("Endereço: %s | Preço base: R$%.2f%n", endereco, preco);
    }
}
