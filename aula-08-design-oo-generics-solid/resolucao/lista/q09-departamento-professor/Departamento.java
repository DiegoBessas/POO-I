// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 9).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Departamento agrega Professores — apenas mantém referências, não cria nem destrói
class Departamento {
    private String nome;
    private List<Professor> professores;

    public Departamento(String nome) {
        this.nome       = nome;
        this.professores = new ArrayList<>();
    }

    // Adição: simplesmente registra a referência ao Professor já existente
    public void adicionarProfessor(Professor p) {
        if (!professores.contains(p)) {
            professores.add(p);
            System.out.println(p.getNome() + " adicionado ao departamento " + nome);
        } else {
            System.out.println(p.getNome() + " já pertence a este departamento.");
        }
    }

    // Remoção: desassocia o Professor, mas ele continua existindo como objeto
    public void removerProfessor(Professor p) {
        if (professores.remove(p)) {
            System.out.println(p.getNome() + " removido do departamento " + nome);
        } else {
            System.out.println(p.getNome() + " não está neste departamento.");
        }
    }

    // Retorna lista imutável — protege o encapsulamento interno
    public List<Professor> getProfessores() {
        return Collections.unmodifiableList(professores);
    }

    public void listarProfessores() {
        System.out.println("\n--- Departamento: " + nome + " ---");
        if (professores.isEmpty()) {
            System.out.println("  (sem professores cadastrados)");
        } else {
            professores.forEach(p -> System.out.println("  • " + p));
        }
    }
}
