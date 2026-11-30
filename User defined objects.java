import java.util.Scanner;
import java.util.ArrayList;

class Student{
    int rollNo;
    String name;
    String depart;
    Student(int rollNo,String name,String depart){
        this.rollNo=rollNo;
        this.name=name;
        this.depart=depart;
    }
    @Override
    public String toString(){
        return rollNo+" "+name+" "+depart;
    }
}

public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Student> s=new ArrayList<>();
		System.out.print("Enter no of Students: ");
		int n=sc.nextInt();
		for(int i=0;i<n;i++){
		    System.out.print("Enter a RollNo: ");
		    int rollNo=sc.nextInt();
		    sc.nextLine();
		    System.out.print("Enter a Student Name: ");
		    String name=sc.nextLine();
		    System.out.print("Enter a Department: ");
		    String depart=sc.nextLine();
		    s.add(new Student(rollNo,name,depart));
		}
		System.out.println("\nBefore Updating");
		for(Student x:s){
		    System.out.println(x);
		}
	    System.out.print("Enter a studentRollNo to update: ");
	    int search=sc.nextInt();
	    boolean found=false;
	    
	    for(int i=0;i<s.size();i++){
	        Student x=s.get(i);
	        if(x.rollNo==search){
	            sc.nextLine();
	            System.out.print("Enter a Name: ");
	            String name=sc.nextLine();
	            System.out.print("Enter a Department: ");
	            String depart=sc.nextLine();
	            Student newst=new Student(search,name,depart);
	            s.set(i,newst);
	            found=true;
	            break;
	            
	        }
	       
	    }
	    if(!found){
	        System.out.println("Student not found");
	    }
 System.out.println("After Updating");
	        for(Student x:s){
	            System.out.println(x);
	        }
	
	}
}
