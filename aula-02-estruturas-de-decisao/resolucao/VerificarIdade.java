import java.util.Scanner;

public class VerificarIdade {
    public static void main(String[] args) {
        int idade = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a sua idade: ");
        
        if (scanner.hasNextInt()) {
            idade = scanner.nextInt();
            
            if (idade < 0) {
                System.out.println("Idade inválida!");
            } else if (idade >= 18) {
                System.out.println("Você é maior de idade.");
            } else {
                System.out.println("Você é menor de idade.");
            }
        } else {
            System.out.println("Entrada inválida. Digite um número.");
        }
        scanner.close();
    }
}