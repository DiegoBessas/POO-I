// Origem: AULA-5-resumo-de-estudo.docx.
// Código igual ao do documento (nenhuma alteração).
public class GerenciadorDeMemoria {

    // Classe interna apenas para demonstração
    static class Relatorio {
        private String titulo;

        public Relatorio(String titulo) {
            this.titulo = titulo;
            System.out.println("Relatório '" + titulo + "' alocado na memória Heap.");
        }

        // O método finalize() é chamado pelo GC antes de destruir o objeto (descontinuado em Java modernos, mas útil para fins didáticos)
        @Override
        protected void finalize() throws Throwable {
            System.out.println("Garbage Collector destruindo o relatório: '" + titulo + "'");
        }
    }

    public static void main(String[] args) {
        // 1. Criamos um objeto. A variável 'rel1' na Stack aponta para o objeto no Heap.
        Relatorio rel1 = new Relatorio("Vendas Anuais");

        // 2. Criamos outro objeto.
        Relatorio rel2 = new Relatorio("Balanço Financeiro");

        // 3. Rompendo a conexão: ao definir rel2 como null, a seta que liga a variável na Stack ao objeto no Heap é apagada. O objeto "Balanço Financeiro" flutua no vazio. Agora ele é elegível para o Garbage Collector.
        rel2 = null; 

        // 4. Aqui nós sobrescrevemos a variável 'rel1' com um NOVO objeto. O antigo objeto ("Vendas Anuais") perde a conexão e também se torna lixo.
        rel1 = new Relatorio("Novo Vendas Anuais");

        // 5. O Comando abaixo é o 'System.gc()'. Ele é como um pedido desesperado ao Java: "Por favor, limpe a memória agora". É **apenas uma sugestão**; a JVM pode ignorá-lo em ambientes de produção. Mas, em nosso pequeno programa, isso forçará a limpeza de memória (e veremos a mensagem do finalize no terminal).
        System.gc();
        System.out.println("Fim da execução.");
    }
}
