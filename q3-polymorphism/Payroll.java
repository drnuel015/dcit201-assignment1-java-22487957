// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 3: Polymorphism (Payroll)

public class Payroll {

    // Adds up the pay of every employee in the array
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total = total + e.calculatePay();
        }
        return total;
    }

    // Bonus of 10% of the employee's pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Bonus of the given percent of the employee's pay
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Uses pattern matching with instanceof to describe each type of employee
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + " worth of goods.";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}