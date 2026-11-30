import java.util.Scanner;
import java.util.ArrayList;
class User{
   String username;
   String password;
   User(String username,String password){
       this.username=username;
       this.password=password;
   }
}
class Booking{
    int bookingId;
    String movieName;
    String customerName;
    int tickets;
    Booking(int bookingId,String movieName,String customerName,int tickets)
    {
        this.bookingId=bookingId;
        this.movieName=movieName;
        this.customerName=customerName;
        this.tickets=tickets;
    }
    void displayBooking(){
        System.out.println("Booking Id: "+bookingId);
        System.out.println("Movie Name: "+movieName);
        System.out.println("Customer Name: "+customerName);
        System.out.println("Tickets: "+tickets);
    }
}
class Theatre{
    int totalSeats=30;
    int availableSeats=30;
    int ticketPrice=150;
    int bookingId=101;
    
    ArrayList<Booking> bookings=new ArrayList<>();
    void bookTicket(String customerName,String movieName,int tickets ){
        if(tickets>0 && tickets<=availableSeats){
            int totalAmount=tickets*ticketPrice;
            Booking b=new Booking(bookingId,movieName,customerName,tickets);
            bookings.add(b);
            availableSeats=availableSeats-tickets;
            System.out.println("Booking Successfull");
            System.out.println("Booking ID: "+bookingId);
            System.out.println("Customer Name: "+customerName);
            System.out.println("Movie Name: "+movieName);
            System.out.println("Ticket Price: "+ticketPrice);
            System.out.println("Total Amount: "+totalAmount);
            bookingId++;
                
            
        }else{
            System.out.println("Sorry! Seats Not Available");
        }
        
        
    }
    void viewSeats(){
        System.out.println("Seat Details...");
        System.out.println("Total Seats: "+totalSeats);
        System.out.println("Booked Seats: "+(totalSeats-availableSeats));
        System.out.println("Available Seats: "+availableSeats);
    }
    void viewAllBooking(){
        System.out.println("All Booking");
        if(bookings.isEmpty()){
            System.out.println("No Booking Found");
        }else{
            for(Booking b: bookings){
                b.displayBooking();
            }
        }
    }
    void cancelTickets(int id,int tickets){
        boolean found=false;
        for(int i=0;i<bookings.size();i++){
            Booking b=bookings.get(i);
            if(b.bookingId==id){
                found=true;
                if(tickets>0 && tickets<=b.tickets){
                    b.tickets=b.tickets-tickets;
                    availableSeats=availableSeats+tickets;
                    System.out.println("CANCELLATION SUCCESSFULL");
                    System.out.println("Booking Id: "+bookingId);
                    System.out.println("Cancelled Tickets: "+tickets);
                    System.out.println("Remaining Tickets: "+b.tickets);
                    if(b.tickets==0){
                        bookings.remove(i);
                        System.out.println("Booking Removed Successfully");
                    }
                }
                else{
                    System.out.println("Invalid Ticket Quantity");
                }
                break;
            }
        }
        if(!found){
            System.out.println("Booking Id Not Found");
        }
    }
}

public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("SIGN UP");
		System.out.print("Enter a UserName: ");
		String username=sc.nextLine();
		System.out.print("Enter a Password: ");
		String password=sc.nextLine();
		User u=new User(username,password);
		System.out.println("Registration Successfull...");
		System.out.print("Enter a UserName: ");
		String name=sc.nextLine();
		System.out.print("Enter a Password: ");
		String pass=sc.nextLine();
		if(u.username.equals(name) && u.password.equals(pass)){
		    System.out.println("Login Successfull..");
		    System.out.println("Welcome "+name);
		    Theatre t=new Theatre();
		    while(true){
		        System.out.println("--->Movie Ticket Booking<---");
		        System.out.println("1.Book Tickets");
		        System.out.println("2.view Available Seats");
		        System.out.println("3.View All Booking");
		        System.out.println("4.Cancel Booking");
		        System.out.println("5.Exit");
		        System.out.print("Enter a Choice: ");
		        int choice=sc.nextInt();
		        switch(choice){
		            case 1:
		                System.out.print("Enter a Number of Tickets: ");
		                int tickets=sc.nextInt();
		                sc.nextLine();
		                System.out.print("Enter a Movie Name: ");
		                String movieName=sc.nextLine();
		                t.bookTicket(name,movieName,tickets);
		                break;
		            case 2:
		                t.viewSeats();
		                break;
		           case 3:
		               t.viewAllBooking();
		               break;
		           case 4:
		               System.out.print("Enter a Booking ID: ");
		               int id=sc.nextInt();
		               System.out.print("Enter Number Of Tickets To Cancel: ");
		               int cancel=sc.nextInt();
		               t.cancelTickets(id,cancel);
		               break;
		          case 5:
		              System.out.println("Thankyou For Using Movie Ticket Booking!");
		              return;
		          default:
		          System.out.println("Invalid Choice");
		          
		                
		        }
		    }
		    
		}else{
		    System.out.println("Invalid Username or Password");
		}
		
	}
}
