/*   
java cursor
-----------
Iterator
ListIterator
Enumeration

class ArrayList
{
    private class itr implements Iterator<>{
        hasNext();
        next();
        remove();
    }
}
Iterator<> iterator(){
    return new itr();
}




*/
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		
		ArrayList li=new ArrayList();
		li.add("Hello");
		li.add('A');
		System.out.println("For Loop");
		for(int i=0;i<a.size();i++){
		    System.out.println(a.get(i));
		}
		System.out.println("For Each");
		for(Integer x:a){
		    System.out.println(x);
		}
		
		for(Object y:li){
		    System.out.println(y);
		}
		System.out.println("Using Iterator");
		
		Iterator<Integer> i=a.iterator();
		while(i.hasNext()){
		  //  System.out.println(i.next());
		  Integer al=i.next();
		  if(al==10){
		      i.remove();
		  }
		  
		}
		System.out.println(a);
		
		System.out.println("ListIterator");
		ListIterator<Integer> l=a.listIterator();
		while(l.hasNext()){
		    l.next();
		}
		while(l.hasPrevious()){
		  //  System.out.println(l.previous());
		  Integer b=l.previous();
		  System.out.println(b);
		  if(b==20){
		      l.set(100);
		  }else if(b==30){
		      l.remove();
		  }else if(b==40){
		      l.add(200);
		  }
		}
		System.out.println(a);
		
	}
}