/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] employees = {

            new Employee("Ama Mensah", "EMP001", 3000),

            new HourlyEmployee("Kojo Asante", "EMP002", 20, 180),

            new CommissionEmployee("Abena Owusu", "EMP003",
                                   2000, 10000, 0.10),

            new Intern("Yaw Boateng", "EMP004")
        };

        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("============================");

        for (Employee employee : employees) {

            System.out.println(employee);

            System.out.println(Payroll.describe(employee));

            System.out.println("----------------------------");
        }

        System.out.printf(
            "TOTAL PAYROLL: GHS %.2f%n",
            Payroll.totalPayroll(employees)
        );

        System.out.println("\nBONUS CALCULATIONS");
        System.out.println("============================");

        System.out.printf(
            "Ama's default 10%% bonus: GHS %.2f%n",
            Payroll.calculateBonus(employees[0])
        );

        System.out.printf(
            "Kojo's 15%% bonus: GHS %.2f%n",
            Payroll.calculateBonus(employees[1], 15)
        );
    }
}