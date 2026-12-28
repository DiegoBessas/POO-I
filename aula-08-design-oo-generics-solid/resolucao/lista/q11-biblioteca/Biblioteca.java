// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questão 11).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// ===== BIBLIOTECA (composição com ItemBiblioteca) =====
class Biblioteca {
    private String nome;
    // COMPOSIÇÃO: os itens são criados e gerenciados pela Biblioteca
    private List<ItemBiblioteca> acervo;

    public Biblioteca(String nome) {
        this.nome   = nome;
        this.acervo = new ArrayList<>();
    }

    public void adicionarItem(ItemBiblioteca item) {
        acervo.add(item);
        System.out.println("Item adicionado ao acervo: " + item.getTitulo());
    }

    // Empréstimo por código
    public void emprestarItem(String codigo) {
        acervo.stream()
              .filter(i -> i.getCodigo().equalsIgnoreCase(codigo))
              .findFirst()
              .ifPresentOrElse(
                  ItemBiblioteca::emprestar,
                  () -> System.out.println("✘ Item com código '" + codigo + "' não encontrado.")
              );
    }

    // Devolução por código
    public void devolverItem(String codigo) {
        acervo.stream()
              .filter(i -> i.getCodigo().equalsIgnoreCase(codigo))
              .findFirst()
              .ifPresentOrElse(
                  ItemBiblioteca::devolver,
                  () -> System.out.println("✘ Item com código '" + codigo + "' não encontrado.")
              );
    }

    // Listagem dos itens disponíveis — polimorfismo: toString() correto para cada tipo
    public void listarDisponiveis() {
        System.out.println("\n=== Itens Disponíveis na " + nome + " ===");
        List<ItemBiblioteca> disponiveis = acervo.stream()
            .filter(ItemBiblioteca::isDisponivel)
            .collect(Collectors.toList());

        if (disponiveis.isEmpty()) {
            System.out.println("  (nenhum item disponível no momento)");
        } else {
            disponiveis.forEach(i -> System.out.println("  • " + i));
        }
    }

    public void listarTodos() {
        System.out.println("\n=== Acervo Completo da " + nome + " ===");
        acervo.forEach(i -> System.out.println("  • " + i));
    }
}
