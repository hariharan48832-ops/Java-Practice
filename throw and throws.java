import java.util.Scanner;

public class Main
{
    static void withdraw(double balance,double amount)  throws Exception{
        if(amount>balance){
            throw new Exception("Something Went Wrong");
        }
        System.out.println("Withdrwal Successfull");
        System.out.println("Remaining Balance: "+(balance-amount));
    }
    
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    double balance=5000;
	    System.out.print("Enter a Withdrawal Amount: ");
	    double amount=sc.nextDouble();
	    try{
	        withdraw(balance,amount);
	    }catch(Exception e){
	        System.out.println(e.getMessage());
	    }
	}
}
