 
import java.util.*; 

public class Booking { 
    Scanner sc = new Scanner(System.in); 
        String Option;
    
        
    //method to show display options 
   void DisplayOption()  { 
        
        // Display options 
        System.out.println("*****************************************"); 
        System.out.println("|   HOTEL MANAGEMENT SYSTEM             |"); 
        System.out.println("*****************************************"); 
        System.out.println("| Options:                              |"); 
        System.out.println("|        1. Add New Customer            |"); 
        System.out.println("|        2. View All Customer           |"); 
        System.out.println("|        3. Search For Customer         |"); 
        System.out.println("|        4. Check Out                   |"); 
        System.out.println("|        5. Update Customer Data        |"); 
        System.out.println("|        6. Exit                        |"); 
        System.out.println("*****************************************"); 

        System.out.print("Select option: "); 

        Option = sc.next(); 
         
        //options to select from 
        switch (Option) { 
            case "1":  
                break; 
            case "2": 
            
                ViewList view = new ViewList(); 
                break; 
            case "3": 
                SearchCustomer search = new SearchCustomer(); 
                break; 
            case "4": 
                CheckOut checkout = new CheckOut(); 
                break; 
            
            case "5": 
                System.exit(0); 
                break; 
            default: 
                System.out.println("Selection Incorrect"); 
                break;  
        } 
        sc.close(); 
    } 
     
}