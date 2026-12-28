public class Ler_Vinte_Numeros_Dizer_Quais_Estao_Entre_Zero_E_Cem {
    public static void main(String[] args) {
        int[] numeros = new int[20];
        
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Ler os números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        
        scanner.close();

        // Mostrar os números entre 0 e 100
        System.out.println("Números entre 0 e 100:");
        int quantidadeEntreZeroECem = 0;
        for (int numero : numeros) {
            // CORREÇÃO: "entre 0 e 100" passa a incluir 0 e 100 (antes eram excluídos).
            if (numero >= 0 && numero <= 100) {
                System.out.println(numero);
                quantidadeEntreZeroECem++;
            }
        }

        // Exibir a quantidade de números entre 0 e 100
        System.out.println("Quantidade de números entre 0 e 100: " + quantidadeEntreZeroECem);
    }
}