import java.util.Scanner;

public class Emprestimo_Bancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Valor do empréstimo: ");
        double valor = scanner.nextDouble();

        System.out.print("Número de parcelas: ");
        int parcelas = scanner.nextInt();

        System.out.print("Salário do solicitante: ");
        double salario = scanner.nextDouble();

        double parcela = valor / parcelas;
        double limite = salario * 0.3;

        if (parcela <= limite) {
            System.out.println("Empréstimo aprovado.");
        } else {
            System.out.println("Empréstimo negado.");
        }

        scanner.close();
    }
}