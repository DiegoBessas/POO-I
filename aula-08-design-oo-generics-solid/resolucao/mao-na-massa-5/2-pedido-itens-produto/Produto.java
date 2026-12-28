/**
 * Exercício 2 - Mão na Massa 5 | POO I - FANS
 *
 * Classe Produto — representa um item disponível no catálogo.
 *
 * No diagrama UML:
 *   - codigo    : int
 *   - valor     : float
 *   - descricao : String
 *
 *   + Produto(codigo : int, valor : float, descricao : String)
 *
 * Deitel (cap. 3): atributos privados garantem encapsulamento;
 * o construtor inicializa o estado do objeto de forma controlada.
 */
public class Produto {

    // --- Atributos (conforme diagrama UML) ---
    private int    codigo;
    private float  valor;
    private String descricao;

    // --- Construtor parametrizado (conforme assinatura do diagrama) ---
    public Produto(int codigo, float valor, String descricao) {
        this.codigo    = codigo;
        this.valor     = valor;
        this.descricao = descricao;
    }

    // --- Getters e Setters ---
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public float getValor() { return valor; }
    public void setValor(float valor) { this.valor = valor; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return String.format("Produto[%03d] '%s' = R$ %.2f", codigo, descricao, valor);
    }
}
