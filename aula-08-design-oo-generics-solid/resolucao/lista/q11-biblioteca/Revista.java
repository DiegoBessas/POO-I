// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 11).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== REVISTA (herda ItemBiblioteca) =====
class Revista extends ItemBiblioteca {
    private int    edicao;
    private String mesAno;

    public Revista(String titulo, String codigo, int edicao, String mesAno) {
        super(titulo, codigo);
        this.edicao  = edicao;
        this.mesAno  = mesAno;
    }

    @Override
    public String getDetalhes() {
        return "Revista | Edição " + edicao + " | " + mesAno;
    }
}
