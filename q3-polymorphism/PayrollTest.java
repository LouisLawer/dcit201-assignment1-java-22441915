// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 3: Polymorphism (Staff Payroll)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Esi Owusu", "S001", 3500.00),
            new HourlyEmployee("Yaw Asante", "H001", 15.00, 180),
            new CommissionEmployee("Akua Darko", "C001", 2000.00, 40000.00, 0.05),
            new Intern("Kwame Nkrumah Jr", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[1].getName() + " ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf("Custom 25%%:  GHS %.2f%n", Payroll.calculateBonus(staff[1], 25));

        System.out.println("\n--- describe() ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
