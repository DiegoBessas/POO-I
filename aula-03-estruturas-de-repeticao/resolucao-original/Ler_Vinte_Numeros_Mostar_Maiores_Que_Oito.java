public class Ler_Vinte_Numeros_Mostar_Maiores_Que_Oito {
    public static void main(String[] args) {
        int[] numeros = new int[20];
        int count = 0;
        
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Ler os números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        
        scanner.close();

        // Mostrar os números maiores que oito
        System.out.println("Números maiores que oito:");
        for (int numero : numeros) {
            if (numero > 8) {
                System.out.println(numero);
                count++;
            }
        }

        // Mostrar a quantidade de números maiores que oito
        System.out.println("Quantidade de números maiores que oito: " + count);
    }
}