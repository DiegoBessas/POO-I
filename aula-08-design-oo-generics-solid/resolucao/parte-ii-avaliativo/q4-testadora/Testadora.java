// Origem: parte-ii-avaliativo-resolucao-de-referencia.docx (Questão 4).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

public class Testadora {

    public static void main(String[] args) {

        // ==================================================
        // PROJETO 1: Hierarquia de Ingresso
        // ==================================================
        System.out.println("========== PROJETO 1: INGRESSOS ==========\n");

        Normal         ingressoNormal  = new Normal(50.00);
        VIP            ingressoVip     = new VIP(150.00, 80.00);
        CamaroteInferior camaroteInf   = new CamaroteInferior(200.00, 100.00, "Setor Leste - Bloco B");
        CamaroteSuperior camaroteSup   = new CamaroteSuperior(200.00, 100.00, 200.00);

        // Polimorfismo: array do tipo base contém objetos de tipos variados
        Ingresso[] ingressos = { ingressoNormal, ingressoVip, camaroteInf, camaroteSup };

        for (Ingresso i : ingressos) {
            i.imprimeValor(); // late binding: versão correta de cada subclasse é chamada
        }

        // Testando comportamentos específicos (downcast quando necessário)
        System.out.println();
        System.out.println("--- Testando localização do CamaroteInferior ---");
        camaroteInf.imprimeLocalizacao();

        System.out.println();
        System.out.println("--- Valor total do CamaroteSuperior ---");
        System.out.printf("Valor total: R$%.2f%n", camaroteSup.getValorTotal());


        // ==================================================
        // PROJETO 2: Hierarquia de Imóvel
        // ==================================================
        System.out.println("\n========== PROJETO 2: IMÓVEIS ==========\n");

        Novo  imovelNovo  = new Novo("Rua das Flores, 100 - Nova Serrana/MG", 350_000.00, 50_000.00);
        Velho imovelVelho = new Velho("Av. Central, 45 - Nova Serrana/MG", 200_000.00, 30_000.00);

        // Polimorfismo com array da superclasse
        Imovel[] imoveis = { imovelNovo, imovelVelho };

        for (Imovel im : imoveis) {
            im.imprimeInfo();
        }

        System.out.println();
        System.out.println("--- Detalhes específicos ---");
        imovelNovo.imprimeAdicional();
        imovelVelho.imprimeDesconto();


        // ==================================================
        // PROJETO 3: Hierarquia de Pessoa (conforme UML)
        // ==================================================
        System.out.println("\n========== PROJETO 3: PESSOAS ==========\n");

        Rica      rica      = new Rica("Rafaela Mendes", 35, 85_000.00);
        Pobre     pobre     = new Pobre("João Batista", 42);
        Miseravel miseravel = new Miseravel("Antônio dos Anjos", 58);

        // Polimorfismo: array de Pessoa
        Pessoa[] pessoas = { rica, pobre, miseravel };

        System.out.println("Pessoas cadastradas:");
        for (Pessoa p : pessoas) {
            // toString() de Pessoa é chamado para todos — mesma referência, tipos diferentes
            System.out.println("  → " + p);
        }

        System.out.println();
        System.out.println("--- Comportamentos específicos ---");
        rica.fazCompras();
        pobre.trabalha();
        miseravel.mendiga();
    }
}
