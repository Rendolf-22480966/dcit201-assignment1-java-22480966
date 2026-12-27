// Name: Agyemang Rendolf | Student ID: 22480966 | Question: 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST-001", 4000.00),
            new HourlyEmployee("Kojo Asare", "ST-002", 25.00, 170.0),
            new CommissionEmployee("Esi Boateng", "ST-003", 3000.00, 10000.00, 0.05),
            new Intern("Yaw Owusu", "IN-004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus for Esi: GHS %.2f%n",
                Payroll.calculateBonus(staff[2]));
        System.out.printf("15%% bonus for Esi: GHS %.2f%n",
                Payroll.calculateBonus(staff[2], 15.0));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}