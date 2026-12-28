import java.util.Scanner;

public class Ler_Sequencia_Numeros_Fazer_Soma {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;

        System.out.println("--- Soma de Números (Digite um negativo para sair) ---");

        // O loop rodará indefinidamente até encontrar o 'break'
        while (true) {
            System.out.print("Digite um número: ");
            int valor = scanner.nextInt();

            // Condição de parada: se o número for negativo
            if (valor < 0) {
                break; 
            }

            soma += valor;
            System.out.println("Soma atual: " + soma);
        }

        System.out.println("\nPrograma encerrado.");
        System.out.println("O resultado final da soma é: " + soma);
        
        scanner.close();
    }
}