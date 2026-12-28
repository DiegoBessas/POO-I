// Origem: lista-de-exercicios-resolucao-de-referencia.docx (Questões 6 e 7).
// Ajuste feito na organização do repositório: somente a linha de import (no documento os imports
// aparecem agrupados num bloco; aqui cada arquivo traz apenas o que usa). O restante é igual ao documento.
import java.util.ArrayList;
import java.util.List;

public class MainFuncionarios {
    public static void main(String[] args) {

        // Lista do tipo Funcionario — aceita qualquer subclasse (polimorfismo por subtipagem)
        List<Funcionario> equipe = new ArrayList<>();

        // Adicionamos objetos de tipos diferentes na mesma lista
        equipe.add(new Gerente("Ana Beatriz",  8000.00));
        equipe.add(new Gerente("Carlos Lima",  9500.00));
        equipe.add(new Desenvolvedor("Diego Souza",   5000.00));
        equipe.add(new Desenvolvedor("Fernanda Costa", 6200.00));
        equipe.add(new Desenvolvedor("Gustavo Reis",   4800.00));

        System.out.println("=== Relatório de Bônus ===\n");

        // O laço trata todos como Funcionario, mas calcularBonus() executa a versão
        // correta de cada subclasse em tempo de execução — isso É polimorfismo!
        for (Funcionario f : equipe) {
            System.out.println(f); // toString() já inclui calcularBonus()
        }

        // Calculando o total de bônus a pagar — ainda usando polimorfismo
        double totalBonuses = equipe.stream()
            .mapToDouble(Funcionario::calcularBonus)
            .sum();

        System.out.printf("%n=== Total de Bônus a Pagar: R$%.2f ===%n", totalBonuses);
    }
}
