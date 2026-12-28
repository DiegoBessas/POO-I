import java.util.Scanner;

public class Calcular_Media_Tres_Notas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double nota3 = scanner.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;
        System.out.printf("A média das notas é: %.2f%n", media);

        if (media >= 7.0) {
            System.out.println("Aprovado");
        } else if (media >= 3.0) {
            System.out.println("Você está em exame");
            System.out.print("Digite a nota do exame: ");
            double notaExame = scanner.nextDouble();
            double mediaFinal = (notaExame + media) / 2;
            System.out.printf("A média final é: %.2f%n", mediaFinal);
            if (mediaFinal >= 5.0) {
                System.out.println("Aprovado no exame");
            } else {
                System.out.println("Reprovado no exame");
            }
        } else {
            System.out.println("Reprovado sem direito a exame");
        }

        scanner.close();
    }
}