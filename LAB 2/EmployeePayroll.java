class Employee {
    int id;
    String name;
    double basicSalary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        basicSalary = salary;
    }

    // Method to be overridden
    double calculateSalary() {
        return basicSalary;
    }

    // Method overloading
    double calculateSalary(double bonus) {
        return basicSalary + bonus;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    // Method overriding
    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

class ContractEmployee extends Employee {

    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name,
                     int days, double wage) {
        super(id, name, 0);
        workingDays = days;
        dailyWage = wage;
    }

    // Method overriding
    @Override
    double calculateSalary() {
        return workingDays * dailyWage;
    }

    // Method overloading
    double calculateSalary(double bonus) {
        return (workingDays * dailyWage) + bonus;
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
                101, "Arun", 30000);

        Employee e2 = new ContractEmployee(
                102, "Rahul", 20, 1000);

        System.out.println("EMPLOYEE PAYROLL");

        e1.display();
        System.out.println("Permanent Salary: Rs. "
                           + e1.calculateSalary());

        System.out.println();

        e2.display();
        System.out.println("Contract Salary: Rs. "
                           + e2.calculateSalary());

        System.out.println("Contract Salary with Bonus: Rs. "
                           + ((ContractEmployee)e2)
                           .calculateSalary(2000));

        System.out.println("Permanent Salary with Bonus: Rs. "
                           + e1.calculateSalary(5000));
    }
}