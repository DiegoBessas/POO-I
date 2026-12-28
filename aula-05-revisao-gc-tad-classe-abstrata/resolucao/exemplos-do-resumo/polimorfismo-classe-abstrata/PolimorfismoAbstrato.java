// Origem: AULA-5-resumo-de-estudo.docx.
// Código igual ao do documento (nenhuma alteração).
public class PolimorfismoAbstrato {

    // 1. A Superclasse Abstrata. O "Molde".
    abstract static class Funcionario {
        // Estado Concreto. Herdado por todas as filhas. Protegido pelo Encapsulamento.
        private String nome;
        private double salarioBase;

        // Construtor. Como não podemos dar 'new Funcionario', esse construtor só será chamado pelas classes filhas usando a palavra 'super()'.
        public Funcionario(String nome, double salarioBase) {
            this.nome = nome;
            this.salarioBase = salarioBase;
        }

        public String getNome() { return nome; }
        public double getSalarioBase() { return salarioBase; }

        // 2. O Método Abstrato. Aqui está o poder! A classe mãe não sabe calcular o bônus, pois cada tipo de funcionário recebe um bônus diferente. Logo, deixamos o método abstrato, obrigando as filhas a implementá-lo.
        public abstract double calcularPagamentoTotal();
    }

    // 3. A Subclasse Concreta (Desenvolvedor). Ela 'extends' (herda) e ASSINA o contrato.
    static class Desenvolvedor extends Funcionario {
        private String linguagem;

        public Desenvolvedor(String nome, double salarioBase, String linguagem) {
            super(nome, salarioBase); // Aciona o construtor da mãe
            this.linguagem = linguagem;
        }

        // Se eu apagar esse método, o Java dará erro de compilação dizendo que quebrei o contrato da Classe Abstrata.
        @Override
        public double calcularPagamentoTotal() {
            // Desenvolvedores ganham o base + 30% de bonificação
            return getSalarioBase() + (getSalarioBase() * 0.30);
        }
    }

    // 4. Outra Subclasse Concreta (Gerente)
    static class Gerente extends Funcionario {
        private double bonusAnualFixado;

        public Gerente(String nome, double salarioBase, double bonusFixado) {
            super(nome, salarioBase);
            this.bonusAnualFixado = bonusFixado;
        }

        @Override
        public double calcularPagamentoTotal() {
            // Gerentes ganham o base + o valor fixado estipulado
            return getSalarioBase() + bonusAnualFixado;
        }
    }

    public static void main(String[] args) {
        // Polimorfismo: Variáveis do tipo genérico (Funcionario) recebem instâncias físicas das subclasses específicas.
        Funcionario dev = new Desenvolvedor("Alice", 4000.0, "Java");
        Funcionario gerente = new Gerente("Bob", 8000.0, 5000.0);

        // Ligação Dinâmica (Late Binding): O Java olha o objeto físico em tempo de execução e aciona o cálculo correto.
        System.out.println("Salário de " + dev.getNome() + ": R$ " + dev.calcularPagamentoTotal());
        System.out.println("Salário de " + gerente.getNome() + ": R$ " + gerente.calcularPagamentoTotal());
    }
}
