package _7_Polymorphism.EmployeesManagement;

class Main {
    static void main() {
        Employee[] employees = new Employee[]{
                new Manager("Bethany", "Link", 1000.00, 100.50),
                new Manager("Scott", "George", 2000.00, 31.99),
                new Developer("John", "Smith", 1500.00, 3),
                new Developer("Robert", "Born", 950.00, 4.2)
        };

        double totalSumToBePaid = 0.00;

        employees[0].calculateSalary();
        employees[0].displayInfo();
        totalSumToBePaid += employees[0].getSalary();

        employees[1].calculateSalary();
        employees[1].displayInfo("Lewis");
        totalSumToBePaid += employees[1].getSalary();

        employees[2].calculateSalary();
        employees[2].displayInfo("James");
        totalSumToBePaid += employees[2].getSalary();

        employees[3].calculateSalary();
        employees[3].displayInfo();
        totalSumToBePaid += employees[3].getSalary();

        System.out.println("\n" + "Total sum to be paid -> " + String.format("%.2f euro", totalSumToBePaid));
    }
}