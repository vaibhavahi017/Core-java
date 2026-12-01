
//this programme for Hashtable int initial capacity as  25 
import java.util.*;
class HashtableDemo1 
{
	public static void main(String[] args) 
	{
		Hashtable h = new Hashtable(25);
		h.put(new Temp(5),"A");
		h.put(new Temp(2),"B");
		h.put(new Temp(6),"C");
		h.put(new Temp(15),"D");
		h.put(new Temp(23),"E");
		h.put(new Temp(16),"F");
		//h.put(new Temp("durga",null));//RE:NPE
		
		System.out.println(h);
	}
}

class Temp
{
	int i;
	Temp(int i){
		this.i=i;
	}
	public int hashCode(){
		return i;//i used for sorting the order 

	}
	public String toString(){//wheter i am trying to print Temp object internally toString() call 
		return i+"";
	}
}