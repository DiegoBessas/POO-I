public class Tres_Numeros_Inteiros {                        // declara a classe pública chamada Tres_Numeros_Inteiros
    public static void main(String[] args) {                 // método principal (ponto de entrada do programa)
        int num1 = 0;                                       // declara e inicializa a variável inteira num1 com 0
        int num2 = 0;                                       // declara e inicializa a variável inteira num2 com 0
        int num3 = 0;                                       // declara e inicializa a variável inteira num3 com 0

        java.util.Scanner scanner = new java.util.Scanner(System.in); // cria um objeto Scanner para ler dados do teclado
        System.out.print("Digite o primeiro número inteiro: ");       // exibe mensagem pedindo o primeiro número
        num1 = scanner.nextInt();                                     // lê um int digitado e armazena em num1
        System.out.print("Digite o segundo número inteiro: ");        // exibe mensagem pedindo o segundo número
        num2 = scanner.nextInt();                                     // lê um int digitado e armazena em num2
        System.out.print("Digite o terceiro número inteiro: ");       // exibe mensagem pedindo o terceiro número
        num3 = scanner.nextInt();                                     // lê um int digitado e armazena em num3

        // calcula o maior dos três assumindo valores distintos
        int maior = num1;                                             // inicializa a variável maior com num1
        if (num2 > maior) {                                           // se num2 for maior que o valor atual de maior…
            maior = num2;                                            // …atualiza maior para num2
        }
        if (num3 > maior) {                                           // se num3 for maior que o valor atual de maior…
            maior = num3;                                            // …atualiza maior para num3
        }

        System.out.println("O maior dos três números é: " + maior);   // imprime o maior valor encontrado
        scanner.close();                                              // fecha o Scanner para liberar o recurso de entrada
    }
}