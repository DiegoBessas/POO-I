// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ❌ Herança com risco de fragilidade
class Conta {
    protected double saldo;

    public void depositar(double valor) {
        saldo += valor;
        registrarTransacao(valor); // detalhe interno exposto às subclasses
    }

    protected void registrarTransacao(double valor) {
        System.out.println("Transação registrada: " + valor);
    }
}
