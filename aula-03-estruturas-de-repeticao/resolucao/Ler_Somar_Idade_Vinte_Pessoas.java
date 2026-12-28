// CORREÇÃO: a chave que fecha a classe estava antes do main, deixando o método fora da classe (não compila). O main foi movido para dentro da classe.
public class Ler_Somar_Idade_Vinte_Pessoas {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
    
        int somaIdades = 0;
        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            int idade = scanner.nextInt();
            somaIdades += idade;
        }
        System.out.println("A soma das idades das 20 pessoas é: " + somaIdades);
        scanner.close();
    }
}
