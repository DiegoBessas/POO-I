// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questões 6 e 7).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Desenvolvedor: bônus de 10% sobre o salário
public class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public double calcularBonus() {
        return getSalario() * 0.10; // 10% de bônus
    }
}
