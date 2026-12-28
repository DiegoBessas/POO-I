// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 4).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.util.ArrayList;
import java.util.List;

class Departamento {
    private String nome;
    private List<Professor> professores; // recebe referências, não cria os objetos

    public Departamento(String nome) {
        this.nome = nome;
        this.professores = new ArrayList<>();
    }

    // Professor é criado externamente e apenas associado ao departamento
    public void adicionarProfessor(Professor p) { professores.add(p); }
    public void removerProfessor(Professor p)   { professores.remove(p); }
    // Quando o Departamento é destruído, os Professores continuam existindo
}
