import java.util.*;

class Employee {

    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class ComparatorJava8 {

    public static void main(String[] args) {

        List<Employee> list = new ArrayList<>();

        list.add(new Employee(101, "Vaibhav", 50000));
        list.add(new Employee(102, "Rahul", 30000));
        list.add(new Employee(103, "Amit", 50000));
        list.add(new Employee(104, "Piyush", 30000));

        Comparator<Employee> c =
            Comparator.comparingInt((Employee e) -> e.salary)
                      .thenComparing(e -> e.name);

        list.sort(c);

        list.forEach(System.out::println);
    }
}