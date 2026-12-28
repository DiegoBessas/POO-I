// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questões 6 e 7).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Gerente: bônus de 20% sobre o salário
public class Gerente extends Funcionario {

    public Gerente(String nome, double salario) {
        super(nome, salario); // aciona o construtor da superclasse
    }

    @Override
    public double calcularBonus() {
        return getSalario() * 0.20; // 20% de bônus
    }
}
