// Origem: AULA-5-resumo-de-estudo.docx.
// Código igual ao do documento (nenhuma alteração).
import java.util.ArrayList;
import java.util.List;

public class SistemaCorporativoFinal {

    // 1. CLASSE ABSTRATA E ENCAPSULAMENTO (Atributos private, métodos getter/setter)
    abstract static class ItemEstoque {
        private int codigo;
        private double precoCusto;

        public ItemEstoque(int codigo, double precoCusto) {
            this.codigo = codigo;
            setPrecoCusto(precoCusto); // Usa o setter para validar já na criação
        }

        public int getCodigo() { return codigo; }

        // Validação no Setter
        public void setPrecoCusto(double preco) {
            if (preco > 0) {
                this.precoCusto = preco;
            } else {
                throw new IllegalArgumentException("O preço de custo deve ser positivo.");
            }
        }

        public double getPrecoCusto() { return precoCusto; }

        // O CONTRATO ABSTRATO
        public abstract double calcularPrecoFinalDeVenda();
    }

    // 2. HERANÇA (Produto Nacional)
    static class ProdutoNacional extends ItemEstoque {
        private double impostoIcms;

        public ProdutoNacional(int codigo, double preco, double imposto) {
            super(codigo, preco);
            this.impostoIcms = imposto;
        }

        // 3. SOBRESCRITA E POLIMORFISMO
        @Override
        public double calcularPrecoFinalDeVenda() {
            return getPrecoCusto() + (getPrecoCusto() * impostoIcms);
        }
    }

    // 2. HERANÇA (Produto Importado)
    static class ProdutoImportado extends ItemEstoque {
        private double taxaImportacao;

        public ProdutoImportado(int codigo, double preco, double taxa) {
            super(codigo, preco);
            this.taxaImportacao = taxa;
        }

        // 3. SOBRESCRITA E POLIMORFISMO
        @Override
        public double calcularPrecoFinalDeVenda() {
            return getPrecoCusto() + taxaImportacao;
        }
    }

    public static void main(String[] args) {
        // 4. ARRAYLIST GENÉRICO E DINÂMICO
        List<ItemEstoque> catalogo = new ArrayList<>();

        // Adicionando produtos usando Polimorfismo (Upcasting para ItemEstoque)
        catalogo.add(new ProdutoNacional(101, 1000.0, 0.18)); // TV (18% ICMS)
        catalogo.add(new ProdutoImportado(202, 1000.0, 300.0)); // Placa de Vídeo (+ 300 de taxa Fixa)

        System.out.println("=== TABELA DE PREÇOS FINAIS ===");

        // 5. O LAÇO MÁGICO DO POLIMORFISMO (O Main não precisa usar 'ifs' para saber o tipo do produto)
        for (ItemEstoque item : catalogo) {
            System.out.println("Produto Cód: " + item.getCodigo() + 
                               " | Preço de Venda: R$ " + item.calcularPrecoFinalDeVenda());
        }

        // 6. DEIXANDO OBJETOS ELEGÍVEIS PARA O GARBAGE COLLECTOR
        catalogo.clear(); // Limpamos o ArrayList. Os produtos perdem sua referência e o GC do Java os varrerá da memória Heap para evitar memory leaks.
    }
}
