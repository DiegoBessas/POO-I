// Origem: AULA-4-resumo-de-estudo.docx, seção 4 (Resolução do enunciado: Cadastro de Veículos).
// Ajuste feito na organização do repositório: somente as linhas de import (no resumo os imports aparecem agrupados
// num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Veiculo> garagem = new ArrayList<>();

        System.out.print("Quantos veículos deseja cadastrar? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Dados do veículo #" + i + ":");
            System.out.print("Marca: ");
            sc.nextLine(); // Consumir quebra de linha
            String marca = sc.nextLine();
            System.out.print("Preço: ");
            double preco = sc.nextDouble();

            garagem.add(new Veiculo(marca, preco));
        }

        System.out.println("\n--- RELATÓRIO DE VEÍCULOS ---");
        for (Veiculo v : garagem) {
            System.out.println(v);
        }

        sc.close();
    }
}
