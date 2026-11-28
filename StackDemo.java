import java.util.*;
class StackDemo
{
	public static void main(String[] args) 
	{
		Stack s = new Stack();
		s.push("A");
		s.push("B");
		s.push("C");
		System.out.println(s);//[A,B,C]
		System.out.println(s.search("A"));//3 because of the Offset  refer notes to understand
		System.out.println(s.search("Q"));//-1 because the object is not present
	}
}
