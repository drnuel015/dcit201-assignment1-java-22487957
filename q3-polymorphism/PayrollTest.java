// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 3: Polymorphism (PayrollTest)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Oliver Twist", "S001", 4500.0),
            new HourlyEmployee("Emmanuel Blessed", "H001", 20.0, 180),
            new CommissionEmployee("Mya Myles", "C001", 2000.0, 30000.0, 0.05),
            new Intern("Franklyn Jackson", "I001")
        };

        System.out.println("=== Staff ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n=== Hourly pay checks ===");
        System.out.println(new HourlyEmployee("Beyonce Hills", "H002", 20.0, 120));
        System.out.println(new HourlyEmployee("Bush Washington", "H003", 20.0, 160));

        System.out.println("\n=== Total Payroll ===");
        System.out.println("GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("\n=== Bonus for " + staff[0].getName() + " ===");
        System.out.println("Default (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("15%: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        System.out.println("\n=== Describe ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}