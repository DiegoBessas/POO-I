/**
 * Exercício 2 - Mão na Massa 5 | POO I - FANS
 *
 * Para compilar e executar (dentro da pasta exercicio2/):
 *   javac Produto.java ItemPedido.java Pedido.java PedidoMain.java
 *   java PedidoMain
 */
public class PedidoMain {

    public static void main(String[] args) {

        // 1. Cria os produtos disponíveis no catálogo
        Produto caneta    = new Produto(1, 3.50f,  "Caneta Azul BIC");
        Produto caderno   = new Produto(2, 29.90f, "Caderno Universitário 200 folhas");
        Produto mochila   = new Produto(3, 149.99f,"Mochila Escolar 30L");

        // 2. Cria um pedido e adiciona itens
        Pedido pedido = new Pedido();

        // ItemPedido associa um Produto a uma quantidade
        pedido.adicionar_item(new ItemPedido(caneta,  5));   // 5 canetas
        pedido.adicionar_item(new ItemPedido(caderno, 2));   // 2 cadernos
        pedido.adicionar_item(new ItemPedido(mochila, 1));   // 1 mochila

        // 3. Exibe o pedido completo
        System.out.println(pedido);

        // 4. Cria um segundo pedido para demonstrar que os Produtos
        //    são reutilizados (associação, não cópia)
        System.out.println("\n--- Segundo pedido ---");
        Pedido pedido2 = new Pedido();
        pedido2.adicionar_item(new ItemPedido(caderno, 10));
        pedido2.adicionar_item(new ItemPedido(caneta,  20));
        System.out.println(pedido2);
    }
}
