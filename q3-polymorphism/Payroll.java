import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            return 0.0;
        }
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e == null) {
            return "No employee record.";
        }
        if (e instanceof HourlyEmployee h) {
            return String.format(
                Locale.US,
                "%s worked %.1f hours.",
                h.getName(),
                h.getHoursWorked()
            );
        }
        if (e instanceof CommissionEmployee c) {
            return String.format(
                Locale.US,
                "%s made GHS %.2f in sales.",
                c.getName(),
                c.getSalesTotal()
            );
        }
        return e.getName() + " is on a fixed amount.";
    }
}
