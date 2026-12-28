// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 3).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Funcionario usa composição com a estratégia (OCP: fechado para modificação, aberto para extensão)
class Funcionario {
    private String nome;
    private double salario;
    private EstrategiaBonus estrategia; // depende da abstração, não de uma implementação concreta

    public Funcionario(String nome, double salario, EstrategiaBonus estrategia) {
        this.nome = nome;
        this.salario = salario;
        this.estrategia = estrategia;
    }

    public double calcularBonus() {
        return estrategia.calcular(salario); // delega para a estratégia injetada
    }

    @Override
    public String toString() {
        return nome + " | Salário: R$" + salario + " | Bônus: R$" + calcularBonus();
    }
}
