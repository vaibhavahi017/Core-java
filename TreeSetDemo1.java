import java.util.*;

class TreeSetDemo1 {
    public static void main(String[] args) {
        TreeSet t = new TreeSet();
        t.add(new StringBuffer("E"));
        t.add(new StringBuffer("Q"));
        t.add(new StringBuffer("A"));
        t.add(new StringBuffer("L"));
      System.out.println(t);// it show classcastException because StringBuffer homogenius is allowed but comparable not
	  //our laptop output is show but in this prograame CCE show
	  //RE:ClassCastException 
    }
}