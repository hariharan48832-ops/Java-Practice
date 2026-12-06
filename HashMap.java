package Studentinfo;
import java.util.HashMap;

public class MapDemo {

	public static void main(String[] args) {
		HashMap<Integer,String> m=new HashMap<>();
		m.put(2,"A");
		m.put(4,null);
		m.put(3, "B");
		m.put(4, "B");
		m.remove(4);
		System.out.println(m);
		System.out.println("Value: "+m.get(4));
		System.out.println(m.get(10));
		System.out.println(m);
		System.out.println(m.containsKey(10));
		System.out.println(m.containsKey(4));
		System.out.println(m.containsKey(2));
		System.out.println(m.containsValue("A"));
		System.out.println(m.size());
		System.out.println(m.isEmpty());
		m.clear();
		System.out.println(m);
		
	}

}
