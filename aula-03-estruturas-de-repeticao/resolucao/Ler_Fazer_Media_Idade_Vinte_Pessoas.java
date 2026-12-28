// CORREÇÃO: a chave que fecha a classe estava antes do main, deixando o método fora da classe (não compila). O main foi movido para dentro da classe.
public class Ler_Fazer_Media_Idade_Vinte_Pessoas {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
    
        int somaIdades = 0;
        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            int idade = scanner.nextInt();
            somaIdades += idade;
        }
        double mediaIdades = (double) somaIdades / 20;
        System.out.println("A média das idades das 20 pessoas é: " + mediaIdades);
        scanner.close();
    }
}
