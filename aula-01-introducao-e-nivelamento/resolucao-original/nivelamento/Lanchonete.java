import java.util.Scanner;

public class Lanchonete {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite a quantidade de sanduíches a fazer: ");
    int qtdSanduiches = sc.nextInt();

    // Calculando em gramas
    double gramasQueijo = qtdSanduiches * 100.0; // 2 fatias de 50g
    double gramasPresunto = qtdSanduiches * 50.0; // 1 fatia de 50g
    double gramasCarne = qtdSanduiches * 100.0; // 1 rodela de 100g

    // Convertendo para quilos (dividindo por 1000)
    System.out.println("Para " + qtdSanduiches + " sanduíches, você precisa comprar:");
    System.out.println("Queijo: " + (gramasQueijo / 1000) + " kg");
    System.out.println("Presunto: " + (gramasPresunto / 1000) + " kg");
    System.out.println("Carne: " + (gramasCarne / 1000) + " kg");

    sc.close();
  }
}