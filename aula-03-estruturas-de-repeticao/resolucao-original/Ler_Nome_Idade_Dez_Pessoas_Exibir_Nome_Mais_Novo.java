public class Ler_Nome_Idade_Dez_Pessoas_Exibir_Nome_Mais_Novo {
    
}
public static void main(String[] args) {
    String[] nomes = new String[10];
    int[] idades = new int[10];
    
    for (int i = 0; i < 10; i++) {
        System.out.print("Digite o nome da pessoa " + (i + 1) + ": ");
        nomes[i] = System.console().readLine();
        
        System.out.print("Digite a idade da pessoa " + (i + 1) + ": ");
        idades[i] = Integer.parseInt(System.console().readLine());
    }
    
    int indiceMaisNovo = 0;
    for (int i = 1; i < 10; i++) {
        if (idades[i] < idades[indiceMaisNovo]) {
            indiceMaisNovo = i;
        }
    }
    
    System.out.println("A pessoa mais nova é: " + nomes[indiceMaisNovo]);
}