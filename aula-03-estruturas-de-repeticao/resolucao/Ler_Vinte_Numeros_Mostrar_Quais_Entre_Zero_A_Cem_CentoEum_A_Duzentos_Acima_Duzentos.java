public class Ler_Vinte_Numeros_Mostrar_Quais_Entre_Zero_A_Cem_CentoEum_A_Duzentos_Acima_Duzentos {
    public static void main(String[] args) {
        int[] numeros = new int[20];
        
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        // Ler os números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }
        
        scanner.close();

        // Mostrar os números entre 0 e 100, entre 101 e 200, e acima de 200
        System.out.println("Números entre 0 e 100:");
        int quantidadeEntreZeroECem = 0;
        for (int numero : numeros) {
            // CORREÇÃO: as faixas pedidas são 0–100, 101–200 e acima de 200. Antes os números 0, 100 e 200
            // não entravam em nenhuma faixa.
            if (numero >= 0 && numero <= 100) {
                System.out.println(numero);
                quantidadeEntreZeroECem++;
            }
        }
        System.out.println("Quantidade de números entre 0 e 100: " + quantidadeEntreZeroECem);

        System.out.println("\nNúmeros entre 101 e 200:");
        int quantidadeEntreCentoEUmEDuzentos = 0;
        for (int numero : numeros) {
            if (numero >= 101 && numero <= 200) {
                System.out.println(numero);
                quantidadeEntreCentoEUmEDuzentos++;
            }
        }
        System.out.println("Quantidade de números entre 101 e 200: " + quantidadeEntreCentoEUmEDuzentos);

        System.out.println("\nNúmeros acima de 200:");
        int quantidadeAcimaDuzentos = 0;
        for (int numero : numeros) {
            if (numero > 200) {
                System.out.println(numero);
                quantidadeAcimaDuzentos++;
            }
        }
        System.out.println("Quantidade de números acima de 200: " + quantidadeAcimaDuzentos);
    }
}