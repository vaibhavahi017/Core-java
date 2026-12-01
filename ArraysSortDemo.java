import java.util.*;
import java.util.Comparator;
class ArraysSortDemo 
{
	public static void main(String[] args) 
	{
		int [] a = {10,5,20,11,6};
		System.out.println("Primitive array before sorting :");
		for (int a1 : a )
		{
			System.out.println(a1);//10,5,20,11,6 insertion order
		}
		Arrays.sort(a);
		System.out.println("Primitive array after sorting :");
		for(int a1 : a){
			System.out.println(a1);//5,6,10,11,20 DNSO ascending order
		}
		
		String [] s ={"A","Z","B"};
		System.out.println("Object array before sorting : ");
		for (String a1 : s){
			System.out.println(a1);//A,Z,B insertion order
			
		}
		
		Arrays.sort(s);
		System.out.println("Object array after sorting :");
		for (String a1 : s){
			System.out.println(a1);//A,B,Z
		}
		
		Arrays.sort(s,new MyComparator());
		System.out.println("Object array after sorting by comparator :");
		for (String a1 : s){
			System.out.println(a1);//Z,B,A
		}
		
	}
}


class MyComparator implements Comparator
{
	public int compare(Object obj1 , Object obj2 ){
		String s1 = obj1.toString();
		String s2 = obj2.toString();
		return s2.compareTo(s1);
	}
}