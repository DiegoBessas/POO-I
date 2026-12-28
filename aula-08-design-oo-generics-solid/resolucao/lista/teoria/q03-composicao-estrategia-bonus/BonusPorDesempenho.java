// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Cada estratégia tem uma única razão para mudar (SRP)
class BonusPorDesempenho implements EstrategiaBonus {
    private double percentual;
    public BonusPorDesempenho(double percentual) { this.percentual = percentual; }

    @Override
    public double calcular(double salario) {
        return salario * percentual;
    }
}
