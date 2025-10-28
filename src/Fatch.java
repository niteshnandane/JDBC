import java.sql.*;                                                           // imports everything from the java.sql package
import java.util.Scanner;

public class Fatch {                                                         // public ="access  Specifier", class=java keyword, Fatch=user define class
    static void main() throws ClassNotFoundException {                       // static keyword=memory mngment,calling without obj,main methed entry point of prog.
        String url="jdbc:mysql://localhost:3306/mydatabase";                 // JDBC connection URL.,3306 =default port mysql, database name is myadatabase
        String username="root";                                              // root is our username
        String password="2000@singot";                                       // password used for login database
        String query="select *from employees;";                              // SQL command that fetches all rows from the employees table.
        try{                                                                 // try block: This block encloses the code that might potentially throw an exception
       Class.forName("com.mysql.jdbc.Driver");                      // used for load Mysql Drivers
            System.out.println("Driver Loaded Successfully !!");
    } catch (ClassNotFoundException e) {                                     // catch bassically used for handle Eceptions
           // throw new RuntimeException(e);
            System.out.println(e.getMessage());                              // print eception massage
        }
        try{
            Connection con=DriverManager.getConnection(url,username,password); // Connection interface=Opens a connection to the database.
            System.out.println("connection Stablished");
            Statement st= con.createStatement();                              //Creates a Statement object to send SQL to the database
           ResultSet res= st.executeQuery(query); //interface                 // excute query and store result
            while(res.next()){                                                //res.next()= used for moves all rows
                int id=res.getInt("id");
                String name= res.getString("name");               // .get method used for Retrieving data from column name
                String job_title=res.getString("job_title");
                Double salary=res.getDouble("salary");
                System.out.println("ID:" +id);
                System.out.println("NAME:" +name);
                System.out.println("JOB_TITLE:" +job_title);
                System.out.println("SALARY:" +salary);
                System.out.println("---------------------------------------");
            }
            res.close(); st.close();   con.close();                        // ----.close(); method used for close connections
            con.close();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
