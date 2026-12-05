import java.util.*;
import java.util.stream.*;

public class HighestString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java", "SpringBoot", "Hibernate", "SQL");

        String result = list.stream()
                .max(Comparator.comparingInt(String::length))
                .get();

        System.out.println(result);  // SpringBoot
    }
}