public class Media_Final {
    public static void main(String[] args) {
        // consider two evaluations
        double nota1 = 0.0;
        double nota2 = 0.0;

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Digite a primeira nota: ");
        nota1 = scanner.nextDouble();
        System.out.print("Digite a segunda nota: ");
        nota2 = scanner.nextDouble();

        double media = (nota1 + nota2) / 2;

        System.out.println("A média final da disciplina é: " + media);
        if (media >= 7.0) {
            System.out.println("Aluno aprovado.");
        } else {
            System.out.println("Aluno reprovado.");
        }
        scanner.close();
    }
}
