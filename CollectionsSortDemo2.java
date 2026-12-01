import java.util.*;
class CollectionsSortDemo2
//For customised sorting order
{
	public static void main(String[] args) 
	{
		ArrayList l = new ArrayList();
		l.add("Z");
		l.add("A");
		l.add("K");
		l.add("N");

		System.out.println("Before Sorting :"+l);//[Z,A,K,N]
		Collections.sort(l,new MyComparator());
		System.out.println("After Sorting :"+l);//[Z,L,N,A]
	}
}


class MyComparator implements Comparator
{
	public int compare(Object obj1,Object obj2){
		String s1 =(String)obj1;
		String s2 =(String)obj2;
		
		return s2.compareTo(s1);
	}
}