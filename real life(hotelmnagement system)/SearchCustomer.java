import java.sql.ResultSet; 
import java.sql.ResultSetMetaData; 
import java.sql.SQLException; 
import java.util.Scanner; 

public class SearchCustomer { 

    SearchCustomer() throws SQLException { 
        Scanner sc = new Scanner(System.in); 

        String customer_id; 
         
        //get the customer ID whose data we want to see 
        System.out.println("Enter Customer ID : "); 
        customer_id = sc.next(); 

        DisplayRecord(customer_id); 
        sc.close(); 

    } 

    private void DisplayRecord(String customer_id) throws SQLException { 
        try { 
            DBUtilities dbUtilities = new DBUtilities(); 
            //query to fetch particular record. 
            String sql_stmt = "SELECT id, name, email, contact_number, room_number FROM customers WHERE id = " 
                    + customer_id; 
            ResultSet resultSet = dbUtilities.ReadRecords(sql_stmt); 

            // process query results 
            if (resultSet.next()) { 

                ResultSetMetaData metaData = resultSet.getMetaData(); 
                int numberOfColumns = metaData.getColumnCount(); 
                System.out.print("Record Found\n"); 

                for (int i = 1; i <= numberOfColumns; i++) { 
                    System.out.printf("%-8s \t", metaData.getColumnName(i)); 
                } 
                System.out.println(); 

                do { 
                    for (int i = 1; i <= numberOfColumns; i++) { 
                        System.out.printf("%-8s \t", resultSet.getObject(i)); 
                    } 
                    System.out.println(); 
                } while (resultSet.next()); 

                System.out.println(); 

            } else { 
                //if record doesn't match 
                System.out.println("No Records Found"); 
            } 

            // close db connection 
            dbUtilities.DisconnectFromDB(); 
        } catch (SQLException ex) { 
            System.out.println("The following error has occured: " + ex.getMessage()); 
        } finally { 
            Booking.DisplayOption(); 
        } 
    } 
}