import java.util.*;
class LinkedHashSetDemo 

{
	public static void main(String[] args) 
	{

		LinkedHashSet h = new LinkedHashSet();//duplicates are not allowed but insertion order are preserved
		h.add("B");
		h.add("C");
		h.add("D");
		h.add("Z");
		h.add(10);
		h.add(null);
		System.out.println(h.add("Z"));
		System.out.println(h);//[B,C,D,Z,10,null]
		
	}
}
