import java.util.Scanner;

public class Bonus_Salario {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Digite o salário do funcionário: R$ ");
        double salario = entrada.nextDouble();
        
        System.out.print("Digite o tempo de serviço (em anos): ");
        int tempoServico = entrada.nextInt();
        
        double percentualBonus;
        
        // Verifica o tempo de serviço para calcular o bônus
        if (tempoServico >= 5) {
            percentualBonus = 0.20; // 20% de bônus para 5 ou mais anos
        } else {
            percentualBonus = 0.10; // 10% de bônus para menos de 5 anos
        }
        
        double valorBonus = salario * percentualBonus;
        double salarioTotal = salario + valorBonus;
        
        System.out.println("\n=== RESULTADO ===");
        System.out.println("Salário: R$ " + String.format("%.2f", salario));
        System.out.println("Tempo de serviço: " + tempoServico + " anos");
        System.out.println("Percentual de bônus: " + (percentualBonus * 100) + "%");
        System.out.println("Valor do bônus: R$ " + String.format("%.2f", valorBonus));
        System.out.println("Salário Total: R$ " + String.format("%.2f", salarioTotal));
        
        entrada.close();
    }
}