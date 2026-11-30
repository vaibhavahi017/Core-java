import java.util.*;

public class SortedMapDemo {
    public static void main(String[] args) {
        
        // TreeMap implements SortedMap
        SortedMap<Integer, String> m = new TreeMap<>();
        
        // Inserting the values from the image
        m.put(101, "A");
        m.put(103, "B");
        m.put(104, "C");
        m.put(107, "D");
        m.put(125, "E");
        m.put(136, "F");
        
        System.out.println("Original Map: " + m);
        System.out.println("---------------------------------");
        
        // 1. firstKey() -> 101
        System.out.println("firstKey()      : " + m.firstKey());
        
        // 2. lastKey() -> 136
        System.out.println("lastKey()       : " + m.lastKey());
        
        // 3. headMap(107) -> {101=A, 103=B, 104=C}
        // Note: headMap is exclusive by default (keys strictly less than 107)
        System.out.println("headMap(107)    : " + m.headMap(107));
        
        // 4. tailMap(107) -> {107=D, 125=E, 136=F}
        // Note: tailMap is inclusive by default (keys greater than or equal to 107)
        System.out.println("tailMap(107)    : " + m.tailMap(107));
        
        // 5. subMap(103, 125) -> {103=B, 104=C, 107=D}
        // Note: subMap includes the fromKey (103) and excludes the toKey (125)
        System.out.println("subMap(103,125) : " + m.subMap(103, 125));
        
        // 6. comparator() -> null
        // Because we used natural ordering (Integers), the comparator is null
        System.out.println("comparator()    : " + m.comparator());
    }
}