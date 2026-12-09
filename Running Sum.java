import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 System.out.print("Enter a Number: ");
	 int n=sc.nextInt();
	 int[] arr=new int[n];
	 System.out.println("Enter Number Of Elements: ");
	 for(int i=0;i<n;i++){
	     arr[i]=sc.nextInt();
	 }
	 int sum=0;
	 for(int i=0;i<arr.length;i++){
	     sum=sum+arr[i];
	     arr[i]=sum;
	 }
	 System.out.print("Result: ");
	 for(int i=0;i<arr.length;i++){
	     System.out.print(arr[i]+" ");
	 }
	}
}
