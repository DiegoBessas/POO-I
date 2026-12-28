// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: VIP (herda Ingresso)
// =============================================
public class VIP extends Ingresso {

    // Valor adicional exclusivo dos ingressos VIP
    protected double valorAdicional;

    public VIP(double valor, double valorAdicional) {
        super(valor);
        this.valorAdicional = valorAdicional;
    }

    // Retorna o valor total: base + adicional
    public double getValorTotal() {
        return valor + valorAdicional;
    }

    @Override
    public void imprimeValor() {
        System.out.printf("Ingresso VIP | Valor base: R$%.2f | Adicional: R$%.2f | Total: R$%.2f%n",
            valor, valorAdicional, getValorTotal());
    }
}
