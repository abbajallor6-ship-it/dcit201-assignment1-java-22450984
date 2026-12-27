
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Dr. Mensah", "STF-01", 6500.0),
            new HourlyEmployee("Efua Addo", "STF-02", 35.0, 175.0),
            new CommissionEmployee("Yaw Osei", "STF-03", 2500.0, 20000.0, 0.08),
            new Intern("Akua Darko", "INT-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}