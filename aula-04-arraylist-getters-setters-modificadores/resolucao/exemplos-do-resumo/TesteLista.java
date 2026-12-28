// Origem: AULA-4-resumo-de-estudo.docx, seção 3 (ArrayList).
// Código igual ao do documento (nenhuma alteração).
import java.util.ArrayList;

public class TesteLista {
    public static void main(String[] args) {
        // Criando lista de nomes
        ArrayList<String> convidados = new ArrayList<>();

        // Adicionando (Sintaxe dinâmica)
        convidados.add("Alice");
        convidados.add("Bob");

        // Acessando e imprimindo
        System.out.println("Primeiro convidado: " + convidados.get(0));
        System.out.println("Total de convidados: " + convidados.size());
    }
}
