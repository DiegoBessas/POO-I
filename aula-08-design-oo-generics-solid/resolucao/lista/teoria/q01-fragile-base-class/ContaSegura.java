// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ✅ Composição — solução robusta
class ContaSegura {
    private Conta conta; // possui uma Conta, não "é" uma Conta estendida

    public ContaSegura(Conta conta) {
        this.conta = conta;
    }

    public void depositar(double valor) {
        conta.depositar(valor);
        System.out.println("Taxa aplicada: " + (valor * 0.01)); // controle total, sem dependência interna
    }
}
