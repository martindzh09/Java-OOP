package _7_Polymorphism.EmployeesManagement;

class Manager extends Employee {
    private final double bonus;

    Manager(String firstName, String lastName, double salary, double bonus) {
        super(firstName, lastName, salary);
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        setSalary(getSalary() + bonus);
    }
}