import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    System.out.print("Enter a Array size: ");
	    int n=sc.nextInt();
	    int[] arr=new int[n];
	    
	    System.out.println("Enter a ArrayElements: ");
	    for(int i=0;i<n;i++){
	        arr[i]=sc.nextInt();
	    }
        System.out.print("Enter a Index: ");
        int index=sc.nextInt();
        try{
            System.out.println(arr[index]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Index");
        }
       
	}
}