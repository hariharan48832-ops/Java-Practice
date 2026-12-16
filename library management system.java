import java.util.Scanner;
import java.util.ArrayList;
class Book{
    private int bookId;
    private String bookName;
    private String bookAuthor;
    private int quantity;
    
    public Book( int bookId,String bookName,String bookAuthor,int quantity){
        this.bookId=bookId;
        this.bookName=bookName;
        this.bookAuthor=bookAuthor;
        this.quantity=quantity;
    }
    
    public int bookId(){
        return bookId;
    }
    public String bookName(){
        return bookName;
    }
    public String bookAuthor(){
        return bookAuthor;
    }
    public int quantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity  ;
    }
    public void displayBooks(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + bookAuthor);
        System.out.println("Quantity: " + quantity);
        System.out.println("-----------------------");
    }
}

public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Book> books=new ArrayList<>();
		int choice;
		do{
		    System.out.println("====Library Managenent System====");
		    System.out.println("1.Add Books");
		    System.out.println("2.View Books");
		    System.out.println("3.Search Books");
		    System.out.println("4.Delete Books");
		    System.out.println("5.issue Books");
		    System.out.println("6.Return Books");
		    System.out.println("7.Exit");
		    
		    System.out.print("Enter A Choice: ");
		    choice=sc.nextInt();
		    
		    switch (choice) {
		        case 1:
		            System.out.print("Enter a Book Id: ");
		            int id=sc.nextInt();
		            sc.nextLine();
		            System.out.print("Enter a Book Name: ");
		            String name=sc.nextLine();
		            System.out.print("Enter a Book Author Name: ");
		            String author=sc.nextLine();
		            System.out.print("Enter a Quantity: ");
		            int qnty=sc.nextInt();
		            
		            Book b1=new Book(id,name,author,qnty);
		            books.add(b1);
		            System.out.println("Book Added Successfully...");
		            break;
		       case 2:
		           if(books.isEmpty()){
		               System.out.println("Books are not available");
		           }else{
		               for(Book b:books){
		               b.displayBooks();
		           }
		           }
		           break;
		      case 3:
		          System.out.print("Enter a Book ID to Search: ");
		          int search=sc.nextInt();
		          boolean found=false;
		          for(Book c:books){
		              if(c.bookId()==search){
		                  System.out.println("Book Found");
		                  found=true;
		                  break;
		              }
		          }
		          if(!found){
		              System.out.println("Book Not Found...");
		          }
		        break;
		     case 4:
		         System.out.print("Enter a ID to Delete: ");
		         int delete=sc.nextInt();
		         boolean del=false;
		         for(int i=0;i<books.size();i++){
		             if(books.get(i).bookId()==delete){
		                 books.remove(i);
		                 del=true;
		                 System.out.println("Deleted Successfully");
		                 break;
		             }
		         }
		         if(!del){
		             System.out.println("Not found");
		         }
		         break;
		         
		         case 5:
		             System.out.print("Enter a Book Id to Issue: ");
		             int issue=sc.nextInt();
		             boolean issued=false;
		             for(Book c:books){
		                 if(c.bookId()==issue){
		                     if(c.quantity()>0){
		                         c.setQuantity(c.quantity()-1);
		                         System.out.println("Book issued Successfully");
		                     }else{
		                         System.out.println("Book not Availble");
		                     }
		                     issued=true;
		                     break;
		                 }
		             }
		             if(!issued){
		                 System.out.println("Book Not Found");
		             }
		            break;
		            case 6:
		            System.out.print("Enter a Book Id to Return: ");
		             int returnId=sc.nextInt();
		             boolean ret=false;
		             for(Book c:books){
		                 if(c.bookId()==returnId){
		                     if(c.quantity()>0){
		                         c.setQuantity(c.quantity()+1);
		                         System.out.println("Book Returned Successfully");
		                     }else{
		                         System.out.println("Book not Availble");
		                     }
		                     ret=true;
		                     break;
		                 }
		             }
		             if(!ret){
		                 System.out.println("Book Not Found");
		             }
		            break;
		            
		            case 7:
		                System.out.println("Thankyou...");
		                break;
		                default:
		                System.out.println("Invalid Choice...");
		    }
		    
		}
		while(choice!=7);
		sc.close();
	}
}
