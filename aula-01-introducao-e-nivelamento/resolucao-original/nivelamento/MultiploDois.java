import java.util.Scanner;

public class MultiploDois {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite um número: ");
    int numero = sc.nextInt();

    // O operador % (módulo) retorna o resto da divisão. Se for 0 dividindo por 2, é múltiplo/par.
    if (numero % 2 == 0) {
      System.out.println("É verdade! O número " + numero + " é um múltiplo de 2.");
    }

    sc.close();
  }
}