// CORREÇÃO: a chave que fecha a classe estava antes do main, deixando o método fora da classe (não compila). O main foi movido para dentro da classe. Além disso, System.console() foi trocado por Scanner: console() devolve null dentro de IDEs (VS Code, Eclipse, IntelliJ) e causaria NullPointerException.
public class Ler_Nome_Idade_Dez_Pessoas_Exibir_Nome_Mais_Novo {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String[] nomes = new String[10];
        int[] idades = new int[10];
    
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o nome da pessoa " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        
            System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
            idades[i] = Integer.parseInt(scanner.nextLine().trim());
        }
    
        int indiceMaisNovo = 0;
        for (int i = 1; i < 10; i++) {
            if (idades[i] < idades[indiceMaisNovo]) {
                indiceMaisNovo = i;
            }
        }
    
        System.out.println("A pessoa mais nova é: " + nomes[indiceMaisNovo]);
        scanner.close();
    }
}
