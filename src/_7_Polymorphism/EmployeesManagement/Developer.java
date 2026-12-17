package _7_Polymorphism.EmployeesManagement;

class Developer extends Employee implements BonusHours {
    private final double extraWorkingHours;

    Developer(String firstName, String lastName, double salary, double extraWorkingHours) {
        super(firstName, lastName, salary);
            this.extraWorkingHours = extraWorkingHours;
    }

    @Override
    public double calculateBonusHours() {
        return extraWorkingHours * 20;
    }

    @Override
    void calculateSalary() {
        setSalary(getSalary() + calculateBonusHours());
    }
}