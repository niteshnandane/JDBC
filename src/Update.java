import java.sql.*;

import static java.lang.Class.forName;

public class Update {
    static void main() {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String password="2000@singot";
        String username="root";
        String sql="update employees set name='rohit' where id=2;";

        try{
           Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver Load Sucessfully");
        }
        catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            Statement st= con.createStatement();
            int aff=st.executeUpdate(sql);
            if(aff>0){
                System.out.println("data update sucessfully ");
            }else{
                System.out.println("data unmatched");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
