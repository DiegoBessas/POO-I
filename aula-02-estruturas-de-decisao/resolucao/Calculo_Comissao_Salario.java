import java.util.Scanner;

public class Calculo_Comissao_Salario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double salarioBase = 1200.0; // Salário base fixo
        double limiteComissao = 2000.0; // Limite mínimo de vendas para receber comissão
        double percentualComissao = 0.10; // Comissão de 10%
        
        System.out.print("Digite o valor total vendido no mês (R$): ");
        double valorVendas = scanner.nextDouble();
        
        // Calcula comissão apenas se o valor vendido for maior que R$ 2.000,00
        double valorComissao = 0.0;
        if (valorVendas > limiteComissao) {
            valorComissao = valorVendas * percentualComissao;
        }
        
        double salarioBruto = salarioBase + valorComissao; // Salário bruto = base + comissão
        
        System.out.println("\n=== RECIBO DE FOLHA DE PAGAMENTO ===");
        System.out.println("Salário Base: R$ " + String.format("%.2f", salarioBase));
        System.out.println("Valor das Vendas: R$ " + String.format("%.2f", valorVendas));
        System.out.println("Comissão (10%): R$ " + String.format("%.2f", valorComissao));
        System.out.println("Salário Bruto: R$ " + String.format("%.2f", salarioBruto));
        
        scanner.close();
    }
}