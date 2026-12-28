import java.util.Scanner;

public class Ler_Idade_Definir_Maioridade_Vinte_Pessoas {
    public static void main(String[] args) {
        int idade;
        int maioridade = 18;
        int contador = 0;
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            idade = scanner.nextInt();

            if (idade >= maioridade) {
                contador++;
            }
        }

        System.out.println("Número de pessoas maiores de idade: " + contador);
        scanner.close();
    }
}