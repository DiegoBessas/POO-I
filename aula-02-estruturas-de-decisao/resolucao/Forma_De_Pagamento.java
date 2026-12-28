import java.util.Scanner;

public class Forma_De_Pagamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Leitura do preço de etiqueta
        System.out.print("Digite o preço de etiqueta do produto (PE): ");
        double precoEtiqueta = scanner.nextDouble();
        
        // Leitura do código de condição de pagamento
        System.out.println("\nCódigos de condição de pagamento:");
        System.out.println("CP 1: À vista em dinheiro ou cheque - 10% de desconto");
        System.out.println("CP 2: À vista com cartão de crédito - 5% de desconto");
        System.out.println("CP 3: Em 2 vezes - Preço normal sem juros");
        System.out.println("CP 4: Em 3 vezes - Preço com 10% de acréscimo");
        System.out.print("\nDigite o código da condição de pagamento (CP): ");
        int codigoPagamento = scanner.nextInt();
        
        double valorFinal;
        String descricao = "";
        
        switch (codigoPagamento) {
            case 1:
                // À vista em dinheiro ou cheque: 10% de desconto
                valorFinal = precoEtiqueta * 0.9;
                descricao = "À vista em dinheiro ou cheque (desconto de 10%)";
                break;
            case 2:
                // À vista com cartão de crédito: 5% de desconto
                valorFinal = precoEtiqueta * 0.95;
                descricao = "À vista com cartão de crédito (desconto de 5%)";
                break;
            case 3:
                // Em 2 vezes: preço normal sem juros
                valorFinal = precoEtiqueta;
                descricao = "Em 2 vezes (sem juros)";
                break;
            case 4:
                // Em 3 vezes: preço com 10% de acréscimo
                valorFinal = precoEtiqueta * 1.1;
                descricao = "Em 3 vezes (com 10% de acréscimo)";
                break;
            default:
                System.out.println("Erro: Código de pagamento inválido!");
                scanner.close();
                return;
        }
        
        // Exibição dos resultados
        System.out.println("\n========== RESULTADO ==========");
        System.out.printf("Preço de etiqueta: R$ %.2f%n", precoEtiqueta);
        System.out.println("Condição de pagamento: " + descricao);
        System.out.printf("Valor a pagar: R$ %.2f%n", valorFinal);
        
        scanner.close();
    }
}