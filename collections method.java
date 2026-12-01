import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Main
{
	public static void main(String[] args) {
	ArrayList<String> al=new ArrayList<>();
	al.add("Banana");
	al.add("Apple");
	al.add("carrot");
	al.add("people");
	al.add("people");
		System.out.println(al);
		Collections.sort(al);
		System.out.println("After Sorting: "+al);
		Collections.reverse(al);
		System.out.println("Reverse: "+al);
		Collections.shuffle(al);
		System.out.println("Shuffle: "+al);
		Collections.swap(al,0,2);
		System.out.println("Swap: "+al);
		
		System.out.println("Min: "+Collections.min(al));
		System.out.println("Max: "+Collections.max(al));
		System.out.println("Freq: "+Collections.frequency(al,"people"));
		Collections.replaceAll(al,"people","Orange");
		System.out.println("Replace: "+al);
		Collections.fill(al,"Fruit");
		System.out.println("Fill: "+al);
	}
}
