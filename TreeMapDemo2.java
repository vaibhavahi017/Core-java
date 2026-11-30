import java.util.*;
//Demo programme for Customised Sorting order
class  TreeMapDemo2
{
	public static void main(String[] args) 
	{
		TreeMap t = new TreeMap(new MyComparator());//used for Customised sorting order
		t.put("XXX",10);
		t.put("AAA",20);
		t.put("ZZZ",30);
		t.put("LLL",40);
		
		System.out.println(t);
		
		}
}

class MyComparator implements Comparator
{
	public int compare(Object obj1,Object obj2){
		String s1 = obj1.toString();//type cast for which type of values are required
		String s2 = obj2.toString();
		return s2.compareTo(s1);
	}
}
