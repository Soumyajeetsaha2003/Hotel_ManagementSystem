import java.sql.SQLException; 
import java.util.Scanner; 

 class AddCustomer { 

    AddCustomer()  { 
       Scanner sc = new Scanner(System.in); 
       System.out.println("Adding New Customer:- "); 
       System.out.println("Enter the total number of new customer's");
       int n = sc.nextInt();
       String name[] = new String[n];
       System.out.println("Enter customer's name: "); 
         for(int i =0; i<n; i++){
          name[i] = sc.next();
        

       
         System.out.println("Enter customer's email: "); 
         String email = sc.next(); 
 
       
         System.out.println("Enter customer's number: "); 
         int contact_number = sc.nextInt(); 
         
        
         System.out.println("Enter room number: "); 
         int room_number = sc.nextInt(); 
        
   
         //query to insert data in DB 
         String sql_stmt = "INSERT INTO customers (name,email,contact_number,room_number) VALUES ('" + name + "','" + email + "','" + contact_number + "','"+ room_number +"')"; 
         System.out.println((i<(n-1))?"Enter customer's name: ":"Job Done");
       } 
        sc.close(); 
    } 
}