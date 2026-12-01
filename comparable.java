import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;
    
    Employee(int id,String name,int salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    public int compareTo(Employee s){
        return this.salary-s.salary;
    }
    
    
    public String toString(){
        return id+" "+name+" "+salary;
    }
    
}
public class Main
{
	public static void main(String[] args) {
	   List<Employee> emp=new ArrayList<>();
	   emp.add(new Employee(101,"Hari",25000));
	   emp.add(new Employee(102,"Arun",35000));
	   emp.add(new Employee(103,"Deepak",18000));
	   emp.add(new Employee(104,"Karthik",45000));
	   emp.add(new Employee(105,"Praveen",30000));
	   Collections.sort(emp);
	   System.out.println(emp);
	}
}
