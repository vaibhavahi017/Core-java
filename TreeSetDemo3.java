//WAP to insert String object into thr TreeSet where all element Should be inserted according to reverseAphabeticalorder?

import java.util.*;
class TreeSetDemo3
{
	public static void main(String[] args) 
	{
		TreeSet t = new TreeSet(new MyComparator());//new MyComparator is MyComparator Class object
		t.add("Roja");
		t.add("Shobharani");
		t.add("RajKumari");
		t.add("GangaBhawani");
		t.add("Ramullmamaa");
	
		System.out.println(t);
	}
}

class MyComparator implements Comparator
{
	public int compare(Object obj1,Object obj2){
		String s1 = (String)obj1;
		String s2 = (String)obj2;
		
		//return s1.compareTo(s2);//Ascending Order
		return s2.compareTo(s1);//Descending order
		//return -s1.compareTo(s2);//Descending Order
		
	}
}