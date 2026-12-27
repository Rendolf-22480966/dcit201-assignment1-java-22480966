// Name: Agyemang Rendolf | Student ID: 22480966 | Question: 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        if (staff == null) {
            return total;
        }
        for (Employee employee : staff) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        if (employee == null) {
            return 0.0;
        }
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        }
        if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " sold GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + " worth of goods.";
        }
        if (employee instanceof Intern) {
            return employee.getName() + " is on a fixed stipend of GHS 1,200.00.";
        }
        return employee.getName() + " is on a fixed monthly salary.";
    }
}