// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 3: Polymorphism (Staff Payroll)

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

    // Uses getRole() and calculatePay() (not the fields) so that each
    // subclass automatically shows its own role and its own pay.
    @Override
    public String toString() {
        return String.format("[%s] %s | %s | GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
