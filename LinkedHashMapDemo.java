import java.util.*;
class LinkedHashMapDemo


{
	public static void main(String[] args) 
	{
		//HashMap m = new HashMap();
		LinkedHashMap m = new LinkedHashMap();
		m.put("chiranjivi",700);
		m.put("balaiah",800);
		m.put("venkatesh",200);
		m.put("nagarjuna",500);
		
		System.out.println(m);
		//System.out.println(m.put("chiranjivi",1000));
		Set s = m.keySet();
		//System.out.println(s);
		
		Set s1 = m.entrySet();
		//System.out.println(s1);
		
		Collection c = m.values();
		//System.out.println(c);
		
		Iterator itr = s1.iterator();
		while(itr.hasNext()){
			Map.Entry m1 =(Map.Entry)itr.next();//map outside interface and Enttry is inner interface
			//System.out.println(m1.getKey()+"========"+m1.getValue());
			if(m1.getKey().equals("nagarjuna")){
				m1.setValue(1000);
			}
			//System.out.println(m);
		}
		
		
	}
}
