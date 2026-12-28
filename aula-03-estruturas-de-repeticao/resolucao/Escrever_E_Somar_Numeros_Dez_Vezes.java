public class Escrever_E_Somar_Numeros_Dez_Vezes {
    
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        // CORREÇÃO (texto): a mensagem dizia "números de 1 a 10", mas a soma é dos 10 números digitados.
        int soma = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int n = scanner.nextInt();
            soma += n;
        }
        System.out.println("A soma dos números digitados é: " + soma);
        scanner.close();
    }
}