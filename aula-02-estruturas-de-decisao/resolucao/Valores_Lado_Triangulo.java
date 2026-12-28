import java.util.Scanner;

public class Valores_Lado_Triangulo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Solicitando os três lados do triângulo
        System.out.print("Digite o primeiro lado do triângulo: ");
        double ladoA = entrada.nextDouble();
        
        System.out.print("Digite o segundo lado do triângulo: ");
        double ladoB = entrada.nextDouble();
        
        System.out.print("Digite o terceiro lado do triângulo: ");
        double ladoC = entrada.nextDouble();
        
        // Validando se os valores podem formar um triângulo
        if (ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA) {
            // Classificando o triângulo
            if (ladoA == ladoB && ladoB == ladoC) {
                System.out.println("\nOs valores " + ladoA + ", " + ladoB + " e " + ladoC + " formam um triângulo EQUILÁTERO.");
            } else if (ladoA == ladoB || ladoB == ladoC || ladoA == ladoC) {
                System.out.println("\nOs valores " + ladoA + ", " + ladoB + " e " + ladoC + " formam um triângulo ISÓSCELES.");
            } else {
                System.out.println("\nOs valores " + ladoA + ", " + ladoB + " e " + ladoC + " formam um triângulo ESCALENO.");
            }
        } else {
            System.out.println("\nOs valores " + ladoA + ", " + ladoB + " e " + ladoC + " NÃO podem formar um triângulo.");
        }
        
        entrada.close();
    }
}