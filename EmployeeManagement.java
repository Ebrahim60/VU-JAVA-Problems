/*Create an abstract class Employee with fields name, id, and abstract method calculateSalary().
Implement subclasses FullTimeEmployee, PartTimeEmployee, and Intern. */

package LabPractice;

abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

class Intern extends Employee {
    double trainingPayment;

    Intern(String name, int id, double trainingPayment) {
        super(name, id);
        this.trainingPayment = trainingPayment;
    }

    double calculateSalary() {
        return trainingPayment;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Ebrahim", 101, 30000);
        Employee e2 = new PartTimeEmployee("Rahim", 102, 500, 40);
        Employee e3 = new Intern("Karim", 103, 8000);

        System.out.println(e1.name + " Salary: " + e1.calculateSalary());
        System.out.println(e2.name + " Salary: " + e2.calculateSalary());
        System.out.println(e3.name + " Salary: " + e3.calculateSalary());
    }
}
