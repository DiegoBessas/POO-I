// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Interface com responsabilidade única: calcular bônus (SRP)
interface EstrategiaBonus {
    double calcular(double salario);
}
