import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Kwame Boateng", "STF-002", 30.0, 175.0),
            new CommissionEmployee("Akua Owusu", "STF-003", 2000.0, 15000.0, 0.08),
            new Intern("Kofi Manu", "STF-004")
        };

        System.out.println("=== Staff Records ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        Employee sample = staff[1]; // Kwame Boateng (HourlyEmployee)
        System.out.printf(
            Locale.US,
            "%n=== Bonus for %s ===%nDefault (10%%): GHS %.2f%nCustom (15%%): GHS %.2f%n",
            sample.getName(),
            Payroll.calculateBonus(sample),
            Payroll.calculateBonus(sample, 15.0)
        );

        System.out.printf(
            Locale.US,
            "%nTotal Payroll: GHS %.2f%n",
            Payroll.totalPayroll(staff)
        );
    }
}
