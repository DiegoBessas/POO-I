// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 11).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== DEMONSTRAÇÃO =====
public class MainBiblioteca {
    public static void main(String[] args) {
        // Autores existem independentemente dos livros (agregação)
        Autor deitel   = new Autor("Harvey Deitel",  "Americano");
        Autor bloch    = new Autor("Joshua Bloch",   "Americano");
        Autor sedgewick = new Autor("Robert Sedgewick", "Americano");

        Biblioteca biblioteca = new Biblioteca("Biblioteca FANS");

        // Adicionando livros e revistas ao acervo
        biblioteca.adicionarItem(new Livro("Java: Como Programar", "L001", deitel,   1600, "Pearson"));
        biblioteca.adicionarItem(new Livro("Effective Java",         "L002", bloch,    412,  "Addison-Wesley"));
        biblioteca.adicionarItem(new Livro("Algorithms",             "L003", sedgewick, 955, "Addison-Wesley"));
        biblioteca.adicionarItem(new Revista("Java Magazine", "R001", 98, "Março/2024"));
        biblioteca.adicionarItem(new Revista("InfoQ Brasil",  "R002", 12, "Abril/2024"));

        biblioteca.listarTodos();

        System.out.println("\n--- Realizando empréstimos ---");
        biblioteca.emprestarItem("L001");
        biblioteca.emprestarItem("R001");
        biblioteca.emprestarItem("L001"); // tentativa de emprestar item já emprestado

        biblioteca.listarDisponiveis();

        System.out.println("\n--- Devolvendo item ---");
        biblioteca.devolverItem("L001");

        biblioteca.listarDisponiveis();
    }
}
