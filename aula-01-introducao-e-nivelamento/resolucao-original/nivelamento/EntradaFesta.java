import java.util.Scanner;

class EntradaFesta {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite a sua idade: ");
    int idade = sc.nextInt();

    if (idade < 18) {
      System.out.println("Infelizmente, você é menor de idade e não pode participar da festa.");
    } else {
      System.out.println("Maioridade confirmada! Seja bem-vindo à festa.");
    }

    sc.close();
  }
}