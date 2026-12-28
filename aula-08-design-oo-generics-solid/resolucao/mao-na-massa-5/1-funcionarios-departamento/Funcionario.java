/**
 * Exercício 1 - Mão na Massa 5 | POO I - FANS
 *
 * Classe Funcionario representa um colaborador da empresa.
 *
 * ASSOCIAÇÃO: Funcionario "conhece" um Departamento (referência ao objeto).
 * Isso é uma associação simples (não composição), pois o Departamento
 * existe independentemente do Funcionario.
 *
 * Deitel (cap. 3, p. 84): "Uma classe pode ter como atributos referências
 * a objetos de outras classes — isso é chamado de relacionamento tem um."
 */
public class Funcionario {

    // --- Atributos (mínimo 2 exigidos) ---
    private String nome;
    private double salario;
    private String cargo;

    // --- Associação com Departamento ("tem um" Departamento) ---
    private Departamento departamento;

    // --- Construtor completo ---
    public Funcionario(String nome, String cargo, double salario, Departamento departamento) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.departamento = departamento;
    }

    // --- Getters e Setters ---
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }

    // --- Método de negócio: aplica reajuste percentual ao salário ---
    public void reajustarSalario(double percentual) {
        this.salario += this.salario * (percentual / 100.0);
    }

    @Override
    public String toString() {
        return String.format(
            "Funcionario{ nome='%s', cargo='%s', salario=R$%.2f, %s }",
            nome, cargo, salario, departamento
        );
    }
}
