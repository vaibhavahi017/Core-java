import java.util.*;
class CollectionsSortDemo 

//EX.demo programme for sorting elements of list according to defalut natural sorting order
{
	public static void main(String[] args) 
	{
		ArrayList l = new ArrayList();
		l.add("Z");
		l.add("A");
		l.add("K");
		l.add("N");
//		l.add(new Integer(10));//RE:CCE
//		l.add(null);//RE:NPE
		System.out.println("Before Sorting :"+l);//[Z,A,K,N]
		Collections.sort(l);
		System.out.println("After Sorting :"+l);//DNSO : [A,K,N,Z]
		
	}
}
