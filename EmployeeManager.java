import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * EmployeeManager — manages a collection of employees.
 * Uses an ArrayList for ordered storage and a HashMap for fast ID lookups.
 *
 * YOUR TASKS:
 *   Part B — Complete: addEmployee, findById, getEmployeesByDepartment
 *   Part D — Complete: removeEmployee, promoteToManager
 */
import java.util.*;

public class EmployeeManager {
    ArrayList<Employee> list = new ArrayList<>();
    HashMap<Integer, Employee> map = new HashMap<>();

    public void addEmployee(Employee e) {
        if (map.containsKey(e.getId()))
            throw new IllegalArgumentException("dup");

        list.add(e);
        map.put(e.getId(), e);
    }

    public Employee findById(int id) {
        return map.get(id);
    }

    public List<Employee>
    getEmployeesByDepartment(String d) {
        List<Employee> output = new ArrayList<>();

        for (Employee e :
                list) {
            if
            (e.getDepartment().equalsIgnoreCase(d)) {
                output.add(e);
            }

        }
        return output;
    }

    public List<Employee>
    getAllEmployees() {
        return list;
    }

    public void removeEmployee(int id)
    {
        if (!map.containsKey(id))
            throw new IllegalArgumentException("not found");
        Employee e = map.get(id);
        list.remove(
                e);
        map.remove(
                id);
    }

    public Manager promoteToManager(int id, int t) {
        Employee e = map.get(id);
        if (e == null) throw new IllegalArgumentException("not found");
        if (e instanceof Manager) throw new IllegalArgumentException("already");
        Manager highest = new Manager(e.getId(), e.getName(), e.getDepartment(), e.getSalary(), t);

        removeEmployee(id);
        addEmployee(highest);
        return highest;
    }


}