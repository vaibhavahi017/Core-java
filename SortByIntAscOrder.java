import java.util.*;
import java.util.stream.*;
//Sort integers in ascending order
public class  SortByIntAscOrder  {
    public static void main(String[] args) {

        List<Integer> list =
            Arrays.asList(50, 20, 80, 10, 40, 30);

        list.stream()
            .sorted(Comparator.naturalOrder())//this is for ascending order
			//.sorted(Comparator.reverseOrder())//this is for desc order
            .forEach(System.out::println);
    }
}