package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

// Importando as classes criadas no pacote entities
import entities.Employee;
import entities.OutsourcedEmployee;

public class Program {

    public static void main(String[] args) {

        // PARTE 1: Configuração Inicial
        // Uso do Locale.US para garantir que o separador decimal seja o ponto (ex: 15.50)
        Locale.setDefault(Locale.US); 
        Scanner sc = new Scanner(System.in);
        
        // Criar a lista vazia que vai guardar todos os funcionários
        List<Employee> list = new ArrayList<>();

        System.out.print("Enter the number of employees: ");
        int n = sc.nextInt();

        // PARTE 2: Loop de Entrada de Dados
        for (int i = 1; i <= n; i++) {
            System.out.println("Employee #" + i + " data:");
            
            System.out.print("Outsourced (y/n)? ");
            char ch = sc.next().charAt(0);
            
            System.out.print("Name: ");
            sc.nextLine(); // Consome a quebra de linha que sobrou do next() anterior
            String name = sc.nextLine();
            
            System.out.print("Hours: ");
            int hours = sc.nextInt();
            
            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();

            // Lógica de decisão para instanciar a classe correta
            if (ch == 'y') {
                System.out.print("Additional charge: ");
                double additionalCharge = sc.nextDouble();
                // Adiciona um funcionário terceirizado na lista
                list.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
            } else {
                // Adiciona um funcionário comum na lista
                list.add(new Employee(name, hours, valuePerHour));
            }
        }

        // PARTE 3: Loop de Saída de Dados (Polimorfismo)
        System.out.println();
        System.out.println("PAYMENTS:");
        for (Employee emp : list) {
            // O Java decide automaticamente qual cálculo de payment() fazer aqui
            System.out.println(emp.getName() + " - $ " + String.format("%.2f", emp.payment()));
        }

        sc.close();
    }
}