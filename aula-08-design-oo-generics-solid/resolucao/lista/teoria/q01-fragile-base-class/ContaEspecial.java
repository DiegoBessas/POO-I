// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 1).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

class ContaEspecial extends Conta {
    // Sobrescreve o hook — comportamento depende da implementação interna da superclasse
    @Override
    protected void registrarTransacao(double valor) {
        super.registrarTransacao(valor);
        System.out.println("Taxa aplicada: " + (valor * 0.01));
    }
}
