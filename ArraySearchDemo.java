import java.util.*;
import static java.util.Arrays.*;
class ArraySearchDemo 
{
	public static void main(String[] args) 
	{
		int [] a ={10,5,20,11,6};//10,5,20,11,6
		Arrays.sort(a);//5,6,10,11,20
		System.out.println(Arrays.binarySearch(a,6));//
		System.out.println(Arrays.binarySearch(a,14));//-5
		
		System.out.println();
		
		String [] s ={"A","Z","B"};//[A,Z,B]
		Arrays.sort(s);//[A,B,Z]
		System.out.println(binarySearch(s,"Z"));//2
		System.out.println(binarySearch(s,"S"));//-3
		
		 System.out.println();
		
		Arrays.sort(s,new MyComparator());//[Z,B,A]
		System.out.println(binarySearch(s,"Z",new MyComparator()));//0
		System.out.println(binarySearch(s,"S",new MyComparator()));//-2
		System.out.println(binarySearch(s,"N"));//Unpredictable Result -4
		System.out.println(binarySearch(s,"N",new MyComparator()));//-2
		
		
	}
}

class MyComparator implements Comparator
{
	public int compare(Object o1,Object o2){
		String s1 =o1.toString();
		String s2 =o2.toString();
		return s2.compareTo(s1);
	}
}
