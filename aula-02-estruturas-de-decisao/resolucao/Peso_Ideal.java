import java.util.Scanner;

public class Peso_Ideal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double altura;
        char sexo;
        double pesoIdeal;
        
        // Entrada de dados
        System.out.print("Digite a altura (em metros): ");
        altura = scanner.nextDouble();
        
        System.out.print("Digite o sexo (M para masculino / F para feminino): ");
        sexo = scanner.next().charAt(0);
        
        // Processamento - Cálculo do peso ideal
        if (sexo == 'M' || sexo == 'm') {
            // Fórmula para homens: P = (72,7 * H) – 58
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F' || sexo == 'f') {
            // Fórmula para mulheres: P = (62,1 * H) – 44,7
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido!");
            scanner.close();
            return;
        }
        
        // Saída de dados
        System.out.println("\n--- Resultado ---");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Sexo: " + (sexo == 'M' || sexo == 'm' ? "Masculino" : "Feminino"));
        System.out.printf("Peso Ideal: %.2f kg\n", pesoIdeal);
        
        scanner.close();
    }
}