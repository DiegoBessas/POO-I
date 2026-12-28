import java.util.Scanner;

public class CampanhaTime {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Número de vitórias: ");
    int vitorias = sc.nextInt();
    System.out.print("Número de empates: ");
    int empates = sc.nextInt();
    System.out.print("Número de derrotas: ");
    int derrotas = sc.nextInt();

    int pontos = (vitorias * 3) + (empates * 1);

    System.out.println("\nResumo da campanha:");
    System.out.println("Vitórias: " + vitorias);
    System.out.println("Empates: " + empates);
    System.out.println("Derrotas: " + derrotas);
    System.out.println("Pontos: " + pontos);

    if (pontos >= 18) {
      System.out.println("O TIME FEZ UMA BOA CAMPANHA");
    } else {
      System.out.println("O TIME DEIXOU A DESEJAR");
    }

    sc.close();
  }
}