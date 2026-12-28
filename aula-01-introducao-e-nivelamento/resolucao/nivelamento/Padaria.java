import java.util.Scanner;

public class Padaria {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    double precoPao = 0.20;
    double precoPaoQueijo = 2.80;
    
    System.out.print("Digite a quantidade de pães franceses vendidos: ");
    int qtdPao = sc.nextInt();
    
    System.out.print("Digite a quantidade de pães de queijo vendidos: ");
    int qtdPaoQueijo = sc.nextInt();

    double totalArrecadado = (qtdPao * precoPao) + (qtdPaoQueijo * precoPaoQueijo);
    double valorPoupanca = totalArrecadado * 0.10; // 10% do total

    System.out.printf("Total arrecadado: R$ %.2f\n", totalArrecadado);
    System.out.printf("Valor a guardar na poupança: R$ %.2f\n", valorPoupanca);

    sc.close();
  }
}