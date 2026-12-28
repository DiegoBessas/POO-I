public class Escrever_E_Somar_Numeros_Dez_Vezes {
    
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        int soma = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int n = scanner.nextInt();
            soma += n;
        }
        System.out.println("A soma dos números de 1 a 10 é: " + soma);
        scanner.close();
    }
}