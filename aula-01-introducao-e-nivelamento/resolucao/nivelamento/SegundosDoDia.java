import java.util.Scanner;

public class SegundosDoDia {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite as horas: ");
    int horas = sc.nextInt();
    
    System.out.print("Digite os minutos: ");
    int minutos = sc.nextInt();
    
    System.out.print("Digite os segundos: ");
    int segundos = sc.nextInt();

    // 1 hora tem 3600 segundos; 1 minuto tem 60 segundos
    int totalSegundos = (horas * 3600) + (minutos * 60) + segundos;

    System.out.println("Já se passaram " + totalSegundos + " segundos desde o início do dia.");

    sc.close();
  }
}