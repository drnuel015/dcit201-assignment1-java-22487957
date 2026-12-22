// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 3: Polymorphism (Intern)

public class Intern extends Employee {

    // Fixed stipend of GHS 1,200 is passed to Employee as the monthly salary
    public Intern(String name, String staffId) {
        super(name, staffId, 1200.0);
    }

    // Only the role is overridden, calculatePay() is inherited
    @Override
    public String getRole() {
        return "Intern";
    }
}