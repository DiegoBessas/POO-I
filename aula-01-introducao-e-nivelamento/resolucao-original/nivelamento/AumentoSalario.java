import java.util.Scanner;

public class AumentoSalario {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o salário atual: R$ ");
    double salarioAtual = sc.nextDouble();

    double aumento = salarioAtual * 0.25;
    double novoSalario = salarioAtual + aumento;

    System.out.printf("O novo salário com 25%% de aumento é: R$ %.2f\n", novoSalario);

    sc.close();
  }
}