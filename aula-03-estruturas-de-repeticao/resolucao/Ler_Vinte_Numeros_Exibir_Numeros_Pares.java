public class Ler_Vinte_Numeros_Exibir_Numeros_Pares {
    public static void main(String[] args) {
        int[] numeros = new int[20];
        int quantidadePares = 0;
        
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Ler os números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        
        scanner.close();

        // Mostrar os números pares
        System.out.println("Números pares:");
        for (int numero : numeros) {
            if (numero % 2 == 0) {
                System.out.println(numero);
                quantidadePares++;
            }
        }

        // Mostrar quantidade de números pares
        System.out.println("Quantidade de números pares: " + quantidadePares);
    }
}