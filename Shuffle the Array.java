import java.util.Scanner;
import java.util.Arrays;

public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int n=sc.nextInt();
		int[] arr=new int[2*n];
		
		System.out.println("Enter number of Elements: ");
		for(int i=0;i<2*n;i++){
		    arr[i]=sc.nextInt();
		}
		
		int[] result=new int[2*n];
		int k=0;
		for(int i=0;i<n;i++){
		   result[k]=arr[i];
		   k++;
		   
		   result[k]=arr[i+n];
		   k++;
		}
		System.out.print("Result: "+Arrays.toString(result));
		
		
	}
}
