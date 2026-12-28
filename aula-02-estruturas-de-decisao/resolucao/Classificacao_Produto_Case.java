import java.util.Scanner;

public class Classificacao_Produto_Case {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o código do produto: ");
        int codigo = sc.nextInt();
        String classificacao;

        // utilizar estrutura switch-case
        switch (codigo) {
            case 1:
                classificacao = "Alimento não-perecível";
                break;
            case 2:
            case 3:
            case 4:
                classificacao = "Alimento perecível";
                break;
            case 5:
            case 6:
                classificacao = "Vestuário";
                break;
            case 7:
                classificacao = "Higiene pessoal";
                break;
            case 8:
            case 9:
            case 10:
                classificacao = "Utensílios domésticos";
                break;
            default:
               
            classificacao = "Inválido";
        }

        System.out.println("Classificação: " + classificacao);
        sc.close();
    }
}
