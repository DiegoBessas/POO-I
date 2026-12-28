/**
 * Exercício 1 - Mão na Massa 5 | POO I - FANS
 *
 * Classe Departamento representa a unidade organizacional à qual
 * um Funcionario pode estar associado.
 *
 * Conceito (Deitel, cap. 3): cada classe encapsula seus atributos
 * com modificador 'private' e expõe comportamento via métodos públicos,
 * garantindo o princípio do encapsulamento.
 */
public class Departamento {

    // --- Atributos (mínimo 2 exigidos) ---
    private String nome;
    private String localizacao;

    // --- Construtor ---
    public Departamento(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
    }

    // --- Getters e Setters ---
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    @Override
    public String toString() {
        return String.format("Departamento{ nome='%s', localizacao='%s' }", nome, localizacao);
    }
}
