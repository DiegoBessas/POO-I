// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questões 6 e 7).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// Superclasse abstrata — Deitel Cap. 10: classes abstratas definem contratos para as subclasses
public abstract class Funcionario {
    private String nome;   // encapsulamento: atributos privados com acesso via getters
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome   = nome;
        this.salario = salario;
    }

    // Método abstrato: cada subclasse DEVE fornecer sua própria implementação (polimorfismo)
    public abstract double calcularBonus();

    public String getNome()    { return nome; }
    public double getSalario() { return salario; }

    @Override
    public String toString() {
        return String.format("%s [%s] | Salário: R$%.2f | Bônus: R$%.2f",
            getNome(), getClass().getSimpleName(), getSalario(), calcularBonus());
    }
}
