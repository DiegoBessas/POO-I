// CORREÇÃO: a chave que fecha a classe estava antes do main, deixando o método fora da classe (não compila). O main foi movido para dentro da classe.
public class Vintes_Vezes_Amo_Algoritmos {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            System.out.println(i + " - Gosto de Estudar Algoritmos!");
        }
    }
}
