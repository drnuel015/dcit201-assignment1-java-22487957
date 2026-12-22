// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 3: Polymorphism (Employee)

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    // Uses getRole() and calculatePay() so each subclass shows its own values
    @Override
    public String toString() {
        return "ID: " + staffId + " | Name: " + name + " | Role: " + getRole()
                + " | Pay: GHS " + String.format("%.2f", calculatePay());
    }
}