import java.util.Scanner;

public class Cofrinho {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Quantidade de moedas de 1 centavo: ");
    int m1 = sc.nextInt();
    System.out.print("Quantidade de moedas de 5 centavos: ");
    int m5 = sc.nextInt();
    System.out.print("Quantidade de moedas de 10 centavos: ");
    int m10 = sc.nextInt();
    System.out.print("Quantidade de moedas de 25 centavos: ");
    int m25 = sc.nextInt();
    System.out.print("Quantidade de moedas de 50 centavos: ");
    int m50 = sc.nextInt();
    System.out.print("Quantidade de moedas de 1 real: ");
    int m100 = sc.nextInt();

    double total = (m1 * 0.01) + (m5 * 0.05) + (m10 * 0.10) + 
                   (m25 * 0.25) + (m50 * 0.50) + (m100 * 1.0);

    System.out.printf("O valor total economizado foi de: R$ %.2f\n", total);

    sc.close();
  }
}