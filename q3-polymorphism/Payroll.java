/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 3 - Polymorphism
 */

public class Payroll {

    public static double totalPayroll(Employee[] employees) {

        double total = 0;

        for (Employee employee : employees) {
            total += employee.calculatePay();
        }

        return total;
    }

    // First bonus method: default 10% bonus
    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    // Second bonus method: bonus using a specified percentage
    public static double calculateBonus(Employee employee, double percentage) {
        return employee.calculatePay() * (percentage / 100);
    }

    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee hourly) {

            return employee.getName() + " worked "
                + hourly.getHoursWorked() + " hours.";

        } else if (employee instanceof CommissionEmployee commission) {

            return employee.getName() + " made sales worth GHS "
                + String.format("%.2f", commission.getSalesTotal()) + ".";

        } else {

            return employee.getName()
                + " receives a fixed monthly amount.";
        }
    }
}