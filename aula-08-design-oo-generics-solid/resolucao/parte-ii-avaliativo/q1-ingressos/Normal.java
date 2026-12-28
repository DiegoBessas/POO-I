// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// =============================================
// SUBCLASSE: Normal (herda Ingresso)
// =============================================
public class Normal extends Ingresso {

    public Normal(double valor) {
        super(valor); // repassa o valor ao construtor da superclasse
    }

    // Sobrescreve imprimeValor() para exibir a categoria
    @Override
    public void imprimeValor() {
        System.out.println("Ingresso Normal");
        System.out.printf("Valor: R$%.2f%n", valor);
    }
}
