// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 11).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ===== ITEM DE BIBLIOTECA (classe abstrata — contrato base) =====
abstract class ItemBiblioteca {
    private String titulo;
    private String codigo;
    private boolean emprestado;

    public ItemBiblioteca(String titulo, String codigo) {
        this.titulo    = titulo;
        this.codigo    = codigo;
        this.emprestado = false;
    }

    // Método abstrato: subclasses fornecem detalhes específicos
    public abstract String getDetalhes();

    public void emprestar() {
        if (!emprestado) {
            emprestado = true;
            System.out.println("✔ '" + titulo + "' emprestado com sucesso.");
        } else {
            System.out.println("✘ '" + titulo + "' já está emprestado.");
        }
    }

    public void devolver() {
        if (emprestado) {
            emprestado = false;
            System.out.println("✔ '" + titulo + "' devolvido com sucesso.");
        } else {
            System.out.println("✘ '" + titulo + "' não estava emprestado.");
        }
    }

    public boolean isDisponivel() { return !emprestado; }
    public String  getTitulo()    { return titulo; }
    public String  getCodigo()    { return codigo; }

    @Override
    public String toString() {
        String status = emprestado ? "[EMPRESTADO]" : "[DISPONÍVEL]";
        return status + " [" + codigo + "] " + titulo + " — " + getDetalhes();
    }
}
