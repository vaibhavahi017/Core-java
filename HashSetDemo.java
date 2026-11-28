import java.util.*;
class HashSetDemo 

{
	public static void main(String[] args) 
	{
		HashSet h = new HashSet();//Duplicates are not allowed and insertion order  not preserved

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
