/****************************************************************************
-->TreeMap is subclass of sortedMap interface.
-->It maintains sorted order (Key based sorting).
-->Data structure red black tree.
-->key object should implements comparable interface.
-->custom sorting also allowed.
-->null key is not allowed.
-->null values is allowed.
-->There is no default capacity.

*******************************************************************************/
import java.util.*;

class Demo implements Comparable<Demo>{
    Integer a;
    Demo(Integer a){
        this.a=a;
    }
    
    public int compareTo(Demo o){
        return o.a.compareTo(a);
    }
    public String toString(){
        return a+" ";
    }
}



public class Main
{
	public static void main(String[] args) {
	  TreeMap<Integer,String> t=new TreeMap<>();
	  t.put(3,"Java");
	  t.put(1,"Hari");
	  t.put(2,"Spring");
	  t.put(18,"Spring");
	  t.put(2,"carrot");
	  t.put(1,"dotnet");
	  t.put(5,null);
	  
	  System.out.println(t);
	  
	  TreeMap<Demo,String> t1=new TreeMap<>();
	  t1.put(new Demo(10),"One");
	  t1.put(new Demo(4),"Two");
	  t1.put(new Demo(2),"Three");
	  t1.put(new Demo(1),"Four");
	  t1.put(new Demo(9),"Five");
	  System.out.println(t1);
	  
	}
}