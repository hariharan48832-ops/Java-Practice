import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Customer: ");
		int m=sc.nextInt();
		System.out.print("Enter a Accounts: ");
		int n=sc.nextInt();
		
		int[][] arr=new int[m][n];
		System.out.println("Enter a Elements: ");
		for(int i=0;i<m;i++){
		    for(int j=0;j<n;j++){
		        arr[i][j]=sc.nextInt();
		    }
		}
		
		int max=0;
		for(int i=0;i<m;i++){
		    int sum=0;
		    for(int j=0;j<n;j++){
		        sum=sum+arr[i][j];
		    }
		    if(sum>max){
		        max=sum;
		    }
		}
		System.out.print("Max: "+max);
	}
}
