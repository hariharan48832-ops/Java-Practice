import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
		int[] arr={5, 10, 15, 20, 25, 30};
		int target=35;
		
		int left=0;
		int right=arr.length-1;
		while(left<right){
		    int sum=arr[left]+arr[right];
		    if(sum==target){
		        System.out.println(arr[left]+" + "+arr[right]+" = "+target);
		        left++;
		        right--;
		    }else if(sum<target){
		        left++;
		    }else if(sum>target){
		        right--;
		    }
		}
	}
}