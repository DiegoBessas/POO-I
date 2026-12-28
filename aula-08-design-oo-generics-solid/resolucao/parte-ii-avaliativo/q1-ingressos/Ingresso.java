// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// CLASSE BASE: Ingresso
// =============================================
public class Ingresso {

    // Atributo protegido: subclasses da hierarquia podem acessar diretamente
    // Deitel Cap. 9: membros protected são herdados e acessíveis nas subclasses
    protected double valor;

    public Ingresso(double valor) {
        this.valor = valor;
    }

    // Método que imprime o valor base do ingresso
    public void imprimeValor() {
        System.out.printf("Valor do ingresso: R$%.2f%n", valor);
    }

    public double getValor() {
        return valor;
    }
}
