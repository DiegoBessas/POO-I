import java.util.Scanner;

public class Gasto_Encher_Tanque {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Preços dos combustíveis
        double precoGasolina = 1.80;
        double precoAlcool = 1.00;
        
        // Entrada de dados
        System.out.print("Informe o tipo de combustível (G - gasolina ou A - álcool): ");
        char tipoCombustivel = scanner.next().toUpperCase().charAt(0);
        
        System.out.print("Informe a capacidade do tanque em litros: ");
        double capacidadeTanque = scanner.nextDouble();
        
        // Cálculo do gasto total
        double gastoTotal;
        String combustivelNome;
        
        if (tipoCombustivel == 'G') {
            gastoTotal = capacidadeTanque * precoGasolina;
            combustivelNome = "Gasolina";
        } else if (tipoCombustivel == 'A') {
            gastoTotal = capacidadeTanque * precoAlcool;
            combustivelNome = "Álcool";
        } else {
            System.out.println("Tipo de combustível inválido!");
            scanner.close();
            return;
        }
        
        // Exibição do resultado
        System.out.println("\n========== RESULTADO ==========");
        System.out.println("Tipo de combustível: " + combustivelNome);
        System.out.println("Capacidade do tanque: " + capacidadeTanque + " litros");
        System.out.printf("Preço por litro: R$ %.2f%n", (tipoCombustivel == 'G' ? precoGasolina : precoAlcool));
        System.out.printf("Gasto total para encher o tanque: R$ %.2f%n", gastoTotal);
        System.out.println("================================");
        
        scanner.close();
    }
}