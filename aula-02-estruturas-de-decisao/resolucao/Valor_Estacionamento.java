import java.util.Scanner;

public class Valor_Estacionamento {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Entrada de dados
        System.out.println("=== CÁLCULO DE VALOR DE ESTACIONAMENTO ===\n");
        
        System.out.print("Digite a hora de entrada: ");
        int he = entrada.nextInt();
        
        System.out.print("Digite o minuto de entrada: ");
        int me = entrada.nextInt();
        
        System.out.print("Digite a hora de saída: ");
        int hs = entrada.nextInt();
        
        System.out.print("Digite o minuto de saída: ");
        int ms = entrada.nextInt();
        
        // Cálculo do tempo de estacionamento em minutos
        int totalMinutosEntrada = he * 60 + me;
        int totalMinutosSaida = hs * 60 + ms;
        int diferencaMinutos = totalMinutosSaida - totalMinutosEntrada;
        
        // Cálculo de horas (cobra hora cheia se passar 1 minuto)
        int horas = diferencaMinutos / 60;
        int minutos = diferencaMinutos % 60;
        
        // Se houver resto de minutos, adiciona mais 1 hora
        if (minutos > 0) {
            horas++;
        }
        
        // Cálculo do valor a ser pago
        double valorPago;
        
        if (horas == 1) {
            valorPago = 4.00;
        } else if (horas == 2) {
            valorPago = 6.00;
        } else if (horas > 2) {
            // R$ 6,00 para 2 horas + R$ 1,00 por hora adicional
            valorPago = 6.00 + (horas - 2) * 1.00;
        } else {
            // Caso de menos de 1 hora (não deveria acontecer com a regra de hora cheia)
            valorPago = 4.00;
        }
        
        // Saída de dados
        System.out.println("\n=== RESULTADO ===");
        System.out.printf("Tempo de estacionamento: %d hora(s)\n", horas);
        System.out.printf("Valor a ser pago: R$ %.2f\n", valorPago);
        
        entrada.close();
    }
}