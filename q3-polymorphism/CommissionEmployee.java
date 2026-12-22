// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 3: Polymorphism (CommissionEmployee)

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    // The base salary is passed up to Employee as its monthly salary
    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    // Pay = base salary (from Employee) + sales x commission rate
    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}