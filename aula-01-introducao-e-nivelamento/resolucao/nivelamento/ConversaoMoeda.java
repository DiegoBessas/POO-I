import java.util.Scanner;

public class ConversaoMoeda {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o valor da cotação do Dólar hoje: R$ ");
    double cotacao = sc.nextDouble();
    
    System.out.print("Digite a quantidade de Dólares (US$): ");
    double dolares = sc.nextDouble();

    double valorEmReais = dolares * cotacao;

    System.out.printf("O valor convertido é de: R$ %.2f\n", valorEmReais);

    sc.close();
  }
}