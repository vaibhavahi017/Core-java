import java.util.*;

class Temp {
     public String toString() 
    {
        return "temp";
    }

    public void finalize() 
    {
        System.out.println("Finalize method called");
    }
}

class WeakHashMapDemo 
{
    public static void main(String[] args) throws Exception 
    {
        WeakHashMap m = new WeakHashMap();
        Temp t = new Temp();
        m.put(t, "durga");
        System.out.println(m);
        t = null;
        System.gc();
        Thread.sleep(5000);
        System.out.println(m);
    }
}