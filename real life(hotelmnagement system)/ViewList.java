
public class ViewList { 

    public ViewList()  { 
       
        DisplayResults(); 
    } 

    private void DisplayResults()  { 
        try { 
            DBUtilities dbUtilities = new DBUtilities(); 
             
            //query to fetch all data from DB 
            String sql_stmt = "SELECT id, name, email, contact_number, room_number FROM customers"; 
            ResultSet resultSet = dbUtilities.ReadRecords(sql_stmt); 

            if (resultSet.next()) { 

                ResultSetMetaData metaData = resultSet.getMetaData(); 
                int numberOfColumns = metaData.getColumnCount(); 
                System.out.print("\nList of Customers\n"); 

                //get all column names 
                for (int i = 1; i <= numberOfColumns; i++) { 
                    System.out.printf("%-8s \t", metaData.getColumnName(i)); 
                } 
                System.out.println(); 
                 
                //get data from database 
                do { 
                    for (int i = 1; i <= numberOfColumns; i++) { 
                        System.out.printf("%-8s \t", resultSet.getObject(i)); 
                    } 
                    System.out.println(); 
                } while (resultSet.next()); 
                 
                System.out.println(); 

            } else { 
                //if no reords are available in DB 
                System.out.println("Customer List is Empty"); 
            } 

            //close db connection 
            dbUtilities.DisconnectFromDB(); 
        } catch (SQLException ex) { 
            System.out.println("The following error has occured: " + ex.getMessage()); 
        } finally { 
            Booking.DisplayOption(); 
        } 
    } 
}
