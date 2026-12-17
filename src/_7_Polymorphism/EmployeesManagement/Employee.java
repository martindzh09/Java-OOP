package _7_Polymorphism.EmployeesManagement;

abstract class Employee {
    String firstName;
    private final String lastName;
    private double salary;

    Employee(String firstName, String lastName, double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    String getLastName() {
        return lastName;
    }

    double getSalary() {
        return salary;
    }

    void setSalary(double salary) {
        this.salary = salary;
    }

    abstract void calculateSalary();

    void displayInfo() {
        System.out.println("\n" + "| " + firstName + " " + lastName + " / " +
                String.format("%.2f euro", salary) + " |");
    }

    void displayInfo(String middleName) {
        System.out.println("\n" + "| " + firstName + " " + middleName + " " + lastName + " / " +
                String.format("%.2f euro", salary) + " |");
    }
}