// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 3: Polymorphism (HourlyEmployee)

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    // First 160 hours at the normal rate, any extra hours at 1.5 times the rate
    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double extraHours = hoursWorked - 160;
        return 160 * hourlyRate + extraHours * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}