import java.util.Scanner;

public class Mensalidade_Plano_Saude {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double mensalidade;
        int idade;
        
        // Entrada de dados
        System.out.print("Digite a idade da pessoa: ");
        idade = scanner.nextInt();
        
        // Processamento - Estrutura de decisão
        if (idade <= 10) {
            mensalidade = 30.00;
        } else if (idade >= 11 && idade <= 29) {
            mensalidade = 60.00;
        } else if (idade >= 30 && idade <= 45) {
            mensalidade = 120.00;
        } else if (idade >= 46 && idade <= 59) {
            mensalidade = 150.00;
        } else {
            mensalidade = 300.00;
        }
        
        // Saída de dados
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Mensalidade do plano de saúde: R$ " + mensalidade);
        
        scanner.close();
    }
}