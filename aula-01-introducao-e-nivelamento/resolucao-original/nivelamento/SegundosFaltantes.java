import java.util.Scanner;

public class SegundosFaltantes {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite as horas: ");
    int horas = sc.nextInt();
    System.out.print("Digite os minutos: ");
    int minutos = sc.nextInt();
    System.out.print("Digite os segundos: ");
    int segundos = sc.nextInt();

    int totalSegundosNoDia = 24 * 3600; // 86400 segundos
    int segundosPassados = (horas * 3600) + (minutos * 60) + segundos;
    int segundosRestantes = totalSegundosNoDia - segundosPassados;

    System.out.println("Ainda faltam " + segundosRestantes + " segundos para o dia terminar.");

    sc.close();
  }
}