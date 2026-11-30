import java.util.*;

public class SortedSetDemo {
    public static void main(String[] args) {
        
        // Using Raw Types (No Generics)
        SortedSet s = new TreeSet();
        
        // Inserting the values
        s.add("A");
        s.add("B");
        s.add("C");
        s.add("D");
        s.add("E");
        s.add("F");
        
        System.out.println("Original Set: " + s);
        System.out.println("---------------------------------");
        
        System.out.println("first()         : " + s.first());
        System.out.println("last()          : " + s.last());
        System.out.println("headSet(D)      : " + s.headSet("D"));
        System.out.println("tailSet(D)      : " + s.tailSet("D"));
        System.out.println("subSet(B,E)     : " + s.subSet("B", "E"));
        System.out.println("comparator()    : " + s.comparator());
    }
}