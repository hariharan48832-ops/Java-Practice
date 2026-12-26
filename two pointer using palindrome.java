import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a No of array Elements: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter a Array Elements:");
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}
		int left=0;
		int right=arr.length-1;
		boolean isPalindrome=true;
		while(left<right){
		    if(arr[left]!=arr[right]){
		        isPalindrome=false;
		        break;
		    }
		        left++;
		        right--;
		}
		System.out.println(arr[left]==arr[right]?"palindrome":"not palindrome");
	}
}
