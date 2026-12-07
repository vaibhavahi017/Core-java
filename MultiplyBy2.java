//Find even numbers, multiply each number by 2, and collect the result into a List.
import java.util.*;
import java.util.stream.*;

public class MultiplyBy2 {

    public static void main(String[] args) {

        // SOURCE
        List<Integer> list =
            Arrays.asList(10, 15, 20, 25, 30, 35);

        // INTERMEDIATE + TERMINAL
        // list.stream().filter(n -> n % 2 == 0).map(n -> n * 2).forEach(System.out::println);

        List<Integer> result = list.stream()

            .filter(n -> n % 2 == 0)

            .map(n -> n * 2)

            .collect(Collectors.toList());

        System.out.println(result);


    }
}