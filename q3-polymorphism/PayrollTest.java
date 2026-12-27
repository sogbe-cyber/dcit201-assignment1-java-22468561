// Name: Sogbe Christopher | ID: 22468561 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "E001", 3000),
            new HourlyEmployee("Kofi", "E002", 20, 170),
            new CommissionEmployee("Esi", "E003", 1500, 10000, 0.05),
            new Intern("Yaw", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Bonus at 10%: GHS " + Payroll.calculateBonus(staff[1]));
        System.out.println("Bonus at 15%: GHS " + Payroll.calculateBonus(staff[1], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
