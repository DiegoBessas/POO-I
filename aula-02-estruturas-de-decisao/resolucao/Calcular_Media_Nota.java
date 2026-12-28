import java.util.Scanner;

public class Calcular_Media_Nota {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        double media = (nota1 + nota2) / 2;

        System.out.printf("A média das notas é: %.2f%n", media);

        // situacoes: >=7 aprovado, =10 aprovado com distinção, >=3 e <7 exame, <3 reprovado
        if (media == 10.0) {
            System.out.println("Aprovado com distinção");
        } else if (media >= 7.0) {
            System.out.println("Aprovado");
        } else if (media >= 3.0) {
            System.out.println("Exame");
        } else {
            System.out.println("Reprovado");
        }

        scanner.close();
    }
}