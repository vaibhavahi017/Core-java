import java.util.*;
import java.util.stream.*;
//find the number starting with 1 
 class StartsWith1 {
    public static void main(String[] args) {

        List<Integer> list =
            Arrays.asList(19,10,20,21,100);
		list.stream().map(String::valueOf).filter(s-> s.startsWith("1")).forEach(System.out::println);

      

    }
}