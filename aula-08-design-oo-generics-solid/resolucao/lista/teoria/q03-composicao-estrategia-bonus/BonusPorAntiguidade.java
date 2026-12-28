// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

class BonusPorAntiguidade implements EstrategiaBonus {
    private int anosDeServico;
    public BonusPorAntiguidade(int anos) { this.anosDeServico = anos; }

    @Override
    public double calcular(double salario) {
        // R$500 por ano de serviço
        return anosDeServico * 500.0;
    }
}
