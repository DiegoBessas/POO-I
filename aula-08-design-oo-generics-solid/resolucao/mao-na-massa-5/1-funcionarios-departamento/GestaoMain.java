/**
 * Exercício 1 - Mão na Massa 5 | POO I - FANS
 *
 * Classe principal que demonstra o sistema de gestão de pessoas.
 *
 * Para compilar e executar (no terminal, dentro da pasta exercicio1/):
 *   javac Departamento.java Funcionario.java GestaoMain.java
 *   java GestaoMain
 */
public class GestaoMain {

    public static void main(String[] args) {

        // 1. Cria os departamentos
        Departamento depto_ti  = new Departamento("Tecnologia da Informação", "Bloco A");
        Departamento depto_rh  = new Departamento("Recursos Humanos", "Bloco B");

        // 2. Cria funcionários já associados a um departamento
        //    Observe: o objeto Departamento é passado como argumento — associação por referência.
        Funcionario f1 = new Funcionario("Diego Silva",   "Desenvolvedor Java", 6500.00, depto_ti);
        Funcionario f2 = new Funcionario("Ana Oliveira",  "Analista de Sistemas", 7200.00, depto_ti);
        Funcionario f3 = new Funcionario("Carlos Mendes", "Gerente de RH",     9000.00, depto_rh);

        // 3. Exibe estado inicial
        System.out.println("=== Sistema de Gestão de Pessoas ===\n");
        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);

        // 4. Aplica reajuste de 10% ao Diego
        System.out.println("\n[Aplicando reajuste de 10% ao funcionário " + f1.getNome() + "...]");
        f1.reajustarSalario(10.0);
        System.out.println(f1);

        // 5. Transfere a Ana para o depto de RH
        System.out.println("\n[Transferindo " + f2.getNome() + " para " + depto_rh.getNome() + "...]");
        f2.setDepartamento(depto_rh);
        System.out.println(f2);
    }
}
