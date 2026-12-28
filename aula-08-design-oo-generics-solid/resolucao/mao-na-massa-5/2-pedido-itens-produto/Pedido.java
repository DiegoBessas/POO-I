import java.util.ArrayList;
import java.util.List;

/**
 * Exercício 2 - Mão na Massa 5 | POO I - FANS
 *
 * Classe Pedido — representa uma ordem de compra, composta por
 * uma coleção de ItemPedidos.
 *
 * No diagrama UML:
 *   - valor_total : float
 *   + adicionar_item(item : ItemPedido) : void
 *   + obter_total()                     : float
 *
 * COMPOSIÇÃO (losango cheio no diagrama):
 *   Pedido "é composto por" ItemPedidos (multiplicidade 1 para 0..*).
 *   Os itens não existem sem o pedido — se o pedido for destruído,
 *   seus itens também são. Isso é composição, não simples associação.
 *
 * Usamos ArrayList<ItemPedido> para representar a coleção de itens,
 * pois ela cresce dinamicamente conforme itens são adicionados.
 *
 * Deitel (cap. 7): ArrayList é uma estrutura de dados de tamanho
 * variável que implementa a interface List — ideal para composições
 * onde a quantidade de elementos não é conhecida antecipadamente.
 */
public class Pedido {

    // --- Atributos ---
    private float               valor_total; // cache do total calculado
    private List<ItemPedido>    itens;       // composição: "é composto por" ItemPedidos

    // --- Construtor: pedido começa vazio ---
    public Pedido() {
        this.itens       = new ArrayList<>();
        this.valor_total = 0.0f;
    }

    /**
     * Adiciona um ItemPedido ao pedido e recalcula o valor total.
     * Conforme a assinatura do diagrama: adicionar_item(item : ItemPedido).
     */
    public void adicionar_item(ItemPedido item) {
        itens.add(item);
        // Atualiza o total incrementalmente para manter consistência
        valor_total += item.calcularSubtotal();
    }

    /**
     * Retorna o valor total do pedido (soma dos subtotais de todos os itens).
     * Conforme a assinatura do diagrama: obter_total() : float.
     *
     * A implementação recalcula percorrendo os itens, garantindo
     * que o valor esteja sempre atualizado (por exemplo, se um item
     * for removido ou sua quantidade alterada).
     */
    public float obter_total() {
        float total = 0.0f;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    // --- Getter apenas leitura da lista de itens ---
    public List<ItemPedido> getItens() { return itens; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== PEDIDO ===\n");
        for (ItemPedido item : itens) {
            sb.append(item).append("\n");
        }
        sb.append(String.format("TOTAL DO PEDIDO: R$ %.2f", obter_total()));
        return sb.toString();
    }
}
