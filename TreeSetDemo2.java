import java.util.*;
class TreeSetDemo2 
{
	public static void main(String[] args) 
	{
		TreeSet t = new TreeSet(new MyComparator());//new MyComparator is MyComparator Class object
		t.add(10);
		t.add(0);
		t.add(15);
		t.add(5);
		t.add(20);
		t.add(20);
		System.out.println(t);
	}
}

class MyComparator implements Comparator
{
	public int compare(Object obj1,Object obj2){
		Integer I1 = (Integer)obj1;
		Integer I2 = (Integer)obj2;
		
		
		//first way we implement and some more way to small way to implement
		if(I1<I2)
			return +1;
		else if(I1>I2)
			return -1;
		else 
			return 0;
			
	//	return I1.compareTo(I2); //DNSO [0,5,10,15,20]
		//return -I1.compareTo(I2);//CSO [20,15,10,5,0]
	//	return I2.compareTo(I1);//Descendding order
	// return -I2.compareTo(I1);//asceneding Order
//	return +1;//insertion Order
//	return -1; //reverse of insertion order
//	return 0;//only first element will be inserted		
	}
}