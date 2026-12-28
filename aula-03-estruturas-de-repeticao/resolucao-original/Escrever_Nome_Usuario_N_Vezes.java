public class Escrever_Nome_Usuario_N_Vezes {
    
}
public static void main(String[] args) {
    java.util.Scanner scanner = new java.util.Scanner(System.in);
    System.out.print("Digite o nome de usuário: ");
    String nomeUsuario = scanner.nextLine();

    System.out.print("Digite o número de vezes para repetir o nome: ");
    int n = scanner.nextInt();

    for (int i = 0; i < n; i++) {
        System.out.println(nomeUsuario);
    }
    scanner.close();
}