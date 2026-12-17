// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 3: Polymorphism (Staff Payroll)

public class HourlyEmployee extends Employee {

    private static final double NORMAL_HOURS = 160;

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

    @Override
    public double calculatePay() {
        if (hoursWorked <= NORMAL_HOURS) {
            return hoursWorked * hourlyRate;
        }
        double overtime = hoursWorked - NORMAL_HOURS;
        return NORMAL_HOURS * hourlyRate + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
