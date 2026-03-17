/**
 * Employee class — represents an employee in the system.
 *
 * YOUR TASK (Part B):
 *   1. Complete the constructor that takes all 4 parameters
 *   2. Add getters for all fields
 *   3. Add setters with validation:
 *      - setName: throw IllegalArgumentException if name is null or empty
 *      - setSalary: throw IllegalArgumentException if salary is negative
 *      - setDepartment: throw IllegalArgumentException if department is null or empty
 *   4. Override toString() to return a readable string like:
 *      "Employee{id=1, name='Ahmed', department='Engineering', salary=3500.0}"
 *   5. Add a getBonus() method that returns 5% of salary (salary * 0.05)
 */
public class Employee {
    private int id;
    private String name;
    private String dep;
    private double sal;

    public Employee(int id, String name, String dep, double sal) {
        if (id <= 0 || name == null || dep == null || sal < 0)
            throw new IllegalArgumentException("bad");

        this.dep = dep ;
        this.sal = sal  ;
        this.id = id;
        this.name = name;

    }

    public int getId(

    ) { return id; }
    public String getName()
    { return name; }
    public String getDepartment()
    { return dep; }
    public double getSalary()
    { return sal; }
    public void setName(String digit) {
        if (digit == null) throw new IllegalArgumentException("bad");
        name = digit;
    }
    public void setDepartment(String d)
    {

        if (d == null) throw new IllegalArgumentException("bad");
        dep = d;
    }

    public void setSalary(double s) {
        if (s < 0) throw new IllegalArgumentException("bad");
        sal = s;
    }

    public double getBonus() {
        return sal * 0.05;
    }
    public String toString() {
        return id + " " + name + " " + dep + " " + sal;
    }
}