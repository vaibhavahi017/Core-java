import java.util.*;
class LinkedListDemo 
{
	public static void main(String[] args) 
	{
		LinkedList l = new LinkedList();
		l.add("Vaibhav");
		l.add(30);
		l.add(null);
		l.add("Vaibhav");
		System.out.println(l);//[Vaibhav,30,null,Vaibhav]
		l.set(0,"Software");//[Software,30,null,Vaibhav] set means replace the element 
		System.out.println(l);
		l.add(0,"Ram");//[Ram,Software,30,null,Vaibhav]
		System.out.println(l);
		l.removeLast();//[Ram,Software,30,null]
		System.out.println(l);
		l.addFirst("Saurabh");//[Saurabh,Ram,Software,30,null]
		System.out.println(l);
		
	}
}
