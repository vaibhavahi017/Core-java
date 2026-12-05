import java.util.*;
import java.util.stream.*;
//find the number starting with 1 and remove the duplicate
 class StartingWith1 {
    public static void main(String[] args) {

        List<Integer> list =
            Arrays.asList(1,10,19,10,20,21,100);
		//list.stream().distinct().map(String::valueOf).filter(s-> s.startsWith("1")).forEach(System.out::println);

//find the count element and remove the duplicate 
     long count =list.stream().distinct().count();
	 System.out.println(count);

    }
}