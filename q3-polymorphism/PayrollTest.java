public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Mensah", "EMP-001", 4500.00),
            new HourlyEmployee("Kofi Owusu", "EMP-002", 25.00, 170), // 160 regular + 10 overtime
            new CommissionEmployee("Yaw Boateng", "EMP-003", 2000.00, 30000.00, 0.05),
            new Intern("Efua Darko", "EMP-004")
        };

        System.out.println("=== STAFF PAYROLL DETAILS ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee target = staff[0]; // Abena Mensah
        System.out.printf("%nDefault 10%% Bonus for %s: GHS %.2f%n", target.getName(), Payroll.calculateBonus(target));
        System.out.printf("Custom 15%% Bonus for %s: GHS %.2f%n", target.getName(), Payroll.calculateBonus(target, 15.0));

        System.out.println("\n=== STAFF DESCRIPTIONS ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

