// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: CamaroteSuperior (herda VIP)
// =============================================
public class CamaroteSuperior extends VIP {

    // Valor adicional próprio, somado ao adicional de VIP
    private double adicionalSuperior;

    public CamaroteSuperior(double valor, double valorAdicionalVip, double adicionalSuperior) {
        super(valor, valorAdicionalVip);
        this.adicionalSuperior = adicionalSuperior;
    }

    // Sobrescreve getValorTotal() para somar também o adicional superior
    @Override
    public double getValorTotal() {
        return valor + valorAdicional + adicionalSuperior;
    }

    @Override
    public void imprimeValor() {
        System.out.printf("Camarote Superior | Valor base: R$%.2f | Adicional VIP: R$%.2f" +
                          " | Adicional Superior: R$%.2f | Total: R$%.2f%n",
            valor, valorAdicional, adicionalSuperior, getValorTotal());
    }
}
