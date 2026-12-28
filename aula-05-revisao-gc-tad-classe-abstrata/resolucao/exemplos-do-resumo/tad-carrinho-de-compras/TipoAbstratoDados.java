// Origem: AULA-5-resumo-de-estudo.docx.
// Código igual ao do documento (nenhuma alteração).
import java.util.ArrayList;
import java.util.List;

public class TipoAbstratoDados {

    // O TAD "Carrinho de Compras". Ele esconde toda a sua lógica interna.
    static class CarrinhoDeCompras {
        // Implementação Oculta: Aqui está o "Como". É privado. Ninguém fora dessa classe consegue ver essa lista diretamente.
        private List<String> itens;

        public CarrinhoDeCompras() {
            this.itens = new ArrayList<>();
        }

        // Interface Pública: Aqui está o "O Quê". É por onde o mundo externo conversa com o Carrinho.
        public void adicionarItem(String item) {
            if (item != null && !item.isEmpty()) {
                itens.add(item);
                System.out.println("Item '" + item + "' adicionado com sucesso.");
            }
        }

        // Veja como não retornamos a lista verdadeira para o mundo externo. Nós devolvemos apenas o tamanho, protegendo a integridade dos dados!
        public int getTotalDeItens() {
            return itens.size();
        }

        public void limparCarrinho() {
            itens.clear();
            System.out.println("Carrinho esvaziado.");
        }
    }

    public static void main(String[] args) {
        // O Main (cliente) está usando o TAD CarrinhoDeCompras.
        CarrinhoDeCompras meuCarrinho = new CarrinhoDeCompras();

        // O cliente chama o comportamento. Ele não sabe o que o método faz por baixo dos panos (Encapsulamento puro).
        meuCarrinho.adicionarItem("Notebook");
        meuCarrinho.adicionarItem("Mousepad");

        // O cliente não consegue fazer 'meuCarrinho.itens.clear()', pois é bloqueado pelos modificadores de acesso (private). Ele DEVE usar a via formal do TAD.
        System.out.println("Total no carrinho: " + meuCarrinho.getTotalDeItens());
    }
}
