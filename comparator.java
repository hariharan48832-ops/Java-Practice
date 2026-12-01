import java.util.*;
class Employee {
    int id;
    String name;
    int salary;

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}
public class Main
{
	public static void main(String[] args) {
	    Comparator<Employee> com=new Comparator<Employee>()
	    {
	        public int compare(Employee e1,Employee e2){
	            int result=Integer.compare(e1.salary,e2.salary);
	            if(result==0){
	                return e1.name.compareTo(e2.name);
	            }
	            return result;
	        }   
	    };
	    
	    
	    
	   List<Employee> list=new ArrayList<>();
	   list.add(new Employee(1, "Hari", 30000));
        list.add(new Employee(2, "Arun", 20000));
        list.add(new Employee(3, "Bala", 30000));
        list.add(new Employee(4, "Kumar", 20000));
        list.add(new Employee(5, "Vijay", 40000));

        Collections.sort(list, com);

        System.out.println(list);
	   
	}
}
