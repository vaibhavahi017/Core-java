import java.util.*;
class IdentityHashMapDemo

{
	public static void main(String[] args) 
	{
		//HashMap m = new HashMap();//.equals() is used in Hashmap for content comparison
		IdentityHashMap m = new IdentityHashMap();//== operator used in IHP for refference comparison
		Integer I1 = new Integer(10);
		Integer I2 = new Integer(10);
		
		m.put(I1,"Pawan");
		m.put(I2,"kalyan");
		
		System.out.println(m);
	}
}
