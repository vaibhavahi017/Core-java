import java.util.*;
//Sort employees by salary
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class Employee01 {
    public static void main(String[] args) {

        List<Employee> list = Arrays.asList(
            new Employee(1, "Vaibhav", 30000),
            new Employee(2, "Rahul", 25000),
            new Employee(3, "Amit", 40000)
        );

        list.stream()
            .sorted(Comparator.comparingDouble(e -> e.salary))
            .forEach(System.out::println);
    }
}