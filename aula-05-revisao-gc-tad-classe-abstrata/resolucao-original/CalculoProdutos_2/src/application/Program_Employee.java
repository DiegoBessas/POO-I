package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

// Importing the classes created in the entities package
import entities.Employee;
import entities.OutsourcedEmployee;

public class Program_Employee {

    public static void main(String[] args) {

        // PART 1: Initial Setup
        // Using Locale.US to ensure the decimal separator is a dot (ex: 15.50)
        Locale.setDefault(Locale.US); 
        Scanner sc = new Scanner(System.in);
        
        // Create the empty list that will store all employees
        List<Employee> list = new ArrayList<>();

        System.out.print("Enter the number of employees: ");
        int n = sc.nextInt();

        // PART 2: Data Entry Loop
        for (int i = 1; i <= n; i++) {
            System.out.println("Employee #" + i + " data:");
            
            System.out.print("Outsourced (y/n)? ");
            char ch = sc.next().charAt(0);
            
            System.out.print("Name: ");
            sc.nextLine(); // Consumes the leftover newline from the previous next()
            String name = sc.nextLine();
            
            System.out.print("Hours: ");
            int hours = sc.nextInt();
            
            System.out.print("Value per hour: ");
            double valuePerHour = sc.nextDouble();

            // Logic to decide which class to instantiate
            if (ch == 'y') {
                System.out.print("Additional charge: ");
                double additionalCharge = sc.nextDouble();
                // Adds an outsourced employee to the list
                list.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
            } else {
                // Adds a regular employee to the list
                list.add(new Employee(name, hours, valuePerHour));
            }
        }

        // PART 3: Data Output Loop (Polymorphism)
        System.out.println();
        System.out.println("PAYMENTS:");
        for (Employee emp : list) {
            // Java automatically decides which payment() calculation to use here
            System.out.println(emp.getName() + " - $ " + String.format("%.2f", emp.payment()));
        }

        sc.close();
    }
}