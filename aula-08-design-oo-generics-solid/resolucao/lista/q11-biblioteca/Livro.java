// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 11).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== LIVRO (herda ItemBiblioteca, agrega Autor) =====
class Livro extends ItemBiblioteca {
    private Autor  autor;    // AGREGAÇÃO: Autor existe independentemente do Livro
    private int    numeroPaginas;
    private String editora;

    public Livro(String titulo, String codigo, Autor autor, int paginas, String editora) {
        super(titulo, codigo);
        this.autor         = autor;
        this.numeroPaginas = paginas;
        this.editora       = editora;
    }

    @Override
    public String getDetalhes() {
        return "Livro | Autor: " + autor + " | " + numeroPaginas + " pgs | " + editora;
    }
}
