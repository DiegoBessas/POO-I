// CORREÇÃO: a chave que fecha a classe estava antes do main, deixando o método fora da classe (não compila). O main foi movido para dentro da classe.
public class Escrever_Nome_Usuario_Dez_Vezes {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Digite o nome de usuário: ");
        String nomeUsuario = scanner.nextLine();

        for (int i = 0; i < 10; i++) {
            System.out.println(nomeUsuario);
        }
        scanner.close();
    }
}
