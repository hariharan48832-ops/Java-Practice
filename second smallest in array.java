import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a no of Array Elements:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter a Array Elements:");
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}
		int small=arr[0];
		int second=Integer.MAX_VALUE;
		for(int i=1;i<arr.length;i++){
		    if(arr[i]<small){
		      
		        second=small;
		          small=arr[i];
		    }else if(arr[i]>small && arr[i]<second){
		        second=arr[i];
		    }
		}
		if(second==Integer.MAX_VALUE){
		    System.out.println("No small value is not found");
		}else{
		  	System.out.println("Smallest: "+small);
		System.out.println("Second: "+second);  
		}
	
	}
	
}
