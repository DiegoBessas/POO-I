// CORREÇÃO: a chave que fecha a classe estava antes do main, deixando o método fora da classe (não compila). O main foi movido para dentro da classe.
public class Soma_Numeros_Um_A_Quinze {
    public static void main(String[] args) {
        int soma = 0;
        for (int i = 1; i <= 15; i++) {
            soma += i;
        }
        System.out.println("A soma dos números de 1 a 15 é: " + soma);
    }
}
