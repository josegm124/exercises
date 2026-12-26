import java.util.*;
import java.util.stream.*;

/*
 * EXERCISE 2: Salary by Department
 *
 * Instructions:
 * Implement totalSalaryByDepartment. It returns the total salary of the
 * ACTIVE employees in each department.
 *
 * - Use the Stream API (no for loops).
 * - A null list returns an empty map.
 * - Map order does not matter.
 *
 * Example 1:
 *   Input:  Ana (DEV, 60000, active), Luis (DEV, 55000, active),
 *           Marta (QA, 40000, active), Pedro (QA, 45000, inactive)
 *   Output: {DEV=115000, QA=40000}
 *
 * Example 2:
 *   Input:  Pedro (QA, 45000, inactive)
 *   Output: {}
 */
public class StreamsJava {

    record Employee(String name, String department, int salary, boolean active) {
    }

    public static Map<String, Integer> totalSalaryByDepartment(List<Employee> employees) {
        if (employees == null) {
            return Map.of();
        }
        return employees.stream()
                .filter(Employee::active)
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.summingInt(Employee::salary)));

    }

    // A) How many ACTIVE employees per department
    public static Map<String, Long> countActiveByDepartment(List<Employee> employees) {
        if(employees == null ){
            return Map.of();
        }
        return employees.stream()
            .filter(Employee::active)
            .collect(Collectors.groupingBy(
                Employee::department, 
                Collectors.counting()
            ));
    }

    // B) Average salary of ACTIVE employees per department
    public static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
        if (employees == null) {
            return Map.of();
        }
        return employees.stream()
            .filter(Employee::active)
            .collect(Collectors.groupingBy(
                Employee::department,
                Collectors.averagingDouble(Employee::salary)
                ));
    }

    public static void main(String[] args) {
        Employee ana = new Employee("Ana", "DEV", 60000, true);
        Employee luis = new Employee("Luis", "DEV", 55000, true);
        Employee marta = new Employee("Marta", "QA", 40000, true);
        Employee pedro = new Employee("Pedro", "QA", 45000, false);

        List<Employee> all = List.of(ana, luis, marta, pedro);
        System.out.println(countActiveByDepartment(all)); // {DEV=2, QA=1}
        System.out.println(averageSalaryByDepartment(all)); // {DEV=57500.0, QA=40000.0}

        System.out.println(totalSalaryByDepartment(List.of(ana, luis, marta, pedro))); // {DEV=115000, QA=40000}
        System.out.println(totalSalaryByDepartment(List.of(pedro))); // {}
    }
}