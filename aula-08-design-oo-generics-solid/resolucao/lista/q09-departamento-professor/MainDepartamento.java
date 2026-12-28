// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 9).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.

public class MainDepartamento {
    public static void main(String[] args) {
        // Professores criados de forma independente do Departamento
        Professor p1 = new Professor("Felipe Oliveira", "POO e Arquitetura");
        Professor p2 = new Professor("Maria Silva",     "Banco de Dados");
        Professor p3 = new Professor("João Rocha",      "Redes de Computadores");

        Departamento cc = new Departamento("Ciência da Computação");
        cc.adicionarProfessor(p1);
        cc.adicionarProfessor(p2);
        cc.adicionarProfessor(p3);
        cc.listarProfessores();

        cc.removerProfessor(p2);
        cc.listarProfessores();

        // p2 ainda existe! A remoção do departamento não o destrói — isso é agregação
        System.out.println("\nProfessor ainda existe: " + p2);
    }
}
