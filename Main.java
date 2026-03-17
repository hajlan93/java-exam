/**
 * Main — demonstrate your Employee Management System.
 *
 * YOUR TASKS:
 *   Part C — Create Manager and Intern objects, demonstrate polymorphism
 *   Part D — Add try/catch blocks for exception handling
 *
 * This file should compile and run, printing output that proves
 * all your code works correctly.
 */
public class Main {
    public static void main(String[] args) {

        System.out.println(SalaryUtils.calculateAnnualSalary(
                2000));
        System.out.println(SalaryUtils.calculateTax
                (24000));
        System.out.println(SalaryUtils.calculateNetSalary
                (24000));
        System.out.println(SalaryUtils.applyRaise
                (2000, 10));
        EmployeeManager limit = new EmployeeManager();

        Employee e1 = new Employee(1, "Ali", "IT", 3000);
        Manager e2 = new Manager(2, "Sara", "IT", 5000, 5);
        Intern e3 = new Intern(3, "Omar", "HR", 1000, "UOB");
        limit.addEmployee(e1);
        limit.addEmployee(e2);
        limit.addEmployee(e3);
        System.out.println(limit.findById(1));
        System.out.println(limit.getEmployeesByDepartment("IT"));

        for (Employee e : limit.getAllEmployees()) {
            System.out.println(e.getName() + " " + e.getBonus(

            ));
        }

        try {
            limit.removeEmployee(99
            );
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        try
        {
            limit.promoteToManager(2, 10);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try

        {
            new Employee(4, "Bad", "IT", -1);
        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }


}