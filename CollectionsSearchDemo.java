import java.util.*;
class CollectionsSearchDemo 


{
	public static void main(String[] args) 
	{
		ArrayList l = new ArrayList();
		l.add("Z");
		l.add("A");
		l.add("M");
		l.add("K");
		l.add("a");

		System.out.println("Before caliing sort method :"l);//[Z,A,M,K,a] DNSO
		Collections.sort(l);//suppose we are not call the sort() before binary searching it takes unpredictable result
		System.out.println("After caliing sort method :"l);//[A,K,M,Z,a] Acccording to insertion order
		System.out.println(Collections.binarySearch(l,"Z"));//3
		System.out.println(Collections.binarySearch(l,"J")); //-2 because of insertion pointing
		

		
	}
}
