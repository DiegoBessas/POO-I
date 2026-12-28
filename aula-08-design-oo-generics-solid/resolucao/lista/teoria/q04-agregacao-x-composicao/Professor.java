// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 4).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

// ✅ AGREGAÇÃO: Professor existe independentemente do Departamento
class Professor {
    private String nome;
    public Professor(String nome) { this.nome = nome; }
    public String getNome() { return nome; }
}
