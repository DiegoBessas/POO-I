// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: CamaroteInferior (herda VIP)
// =============================================
// Herança de 2º nível: CamaroteInferior é um VIP, que por sua vez é um Ingresso
public class CamaroteInferior extends VIP {

    // Localização é exclusiva do Camarote Inferior
    private String localizacao;

    public CamaroteInferior(double valor, double valorAdicional, String localizacao) {
        super(valor, valorAdicional); // aciona o construtor de VIP
        this.localizacao = localizacao;
    }

    // Getter da localização
    public String getLocalizacao() {
        return localizacao;
    }

    // Imprime a localização do camarote
    public void imprimeLocalizacao() {
        System.out.println("Localização do Camarote Inferior: " + localizacao);
    }

    @Override
    public void imprimeValor() {
        System.out.printf("Camarote Inferior [%s] | Valor base: R$%.2f | Adicional: R$%.2f | Total: R$%.2f%n",
            localizacao, valor, valorAdicional, getValorTotal());
    }
}
