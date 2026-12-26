import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a no of Array Elements:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter a Array Elements:");
		for(int i=0;i<arr.length;i++){
		    arr[i]=sc.nextInt();
		}
		int left=0;
		int right=0;
		while(right<arr.length){
		    if(arr[right]!=0){
		        int temp=arr[left];
		        arr[left]=arr[right];
		        arr[right]=temp;
		        left++;
		       
		    }
		    right++;
		}
		System.out.println("After Removing all zeros");
		for(int i=0;i<n;i++){
		    System.out.print(arr[i]+" ");
		}
	}
}
