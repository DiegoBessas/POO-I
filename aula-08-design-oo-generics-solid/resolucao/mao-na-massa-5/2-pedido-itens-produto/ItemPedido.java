/**
 * Exercício 2 - Mão na Massa 5 | POO I - FANS
 *
 * Classe ItemPedido — representa um item dentro de um pedido,
 * associando uma quantidade a um Produto específico.
 *
 * No diagrama UML:
 *   - quantidade : int
 *   + ItemPedido(produto : Produto, quantidade : int)
 *
 * ASSOCIAÇÃO: ItemPedido "tem um" Produto (relação 0..* para 1).
 * Cada ItemPedido aponta para exatamente 1 Produto, mas um mesmo
 * Produto pode aparecer em vários ItemPedidos.
 *
 * Deitel (cap. 3, p. 88): objetos colaboram enviando mensagens uns
 * aos outros — aqui, o ItemPedido delega ao Produto a informação do preço.
 */
public class ItemPedido {

    // --- Atributos ---
    private int     quantidade;
    private Produto produto;   // associação: "tem um" Produto

    // --- Construtor (conforme assinatura do diagrama) ---
    public ItemPedido(Produto produto, int quantidade) {
        this.produto    = produto;
        this.quantidade = quantidade;
    }

    // --- Getters e Setters ---
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    /**
     * Calcula o subtotal deste item: preço unitário × quantidade.
     * O valor do produto é acessado via getMessage ao objeto Produto associado.
     */
    public float calcularSubtotal() {
        return produto.getValor() * quantidade;
    }

    @Override
    public String toString() {
        return String.format("  ItemPedido{ %s  x%d  subtotal=R$%.2f }",
            produto, quantidade, calcularSubtotal());
    }
}
