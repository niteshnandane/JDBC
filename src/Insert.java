import java.sql.*;
public class Insert {
    static void main() {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String username="root";
        String password="2000@singot";
        String query="insert into employees(id,name,job_title,salary) value(1,'rishabh','data engineer',55000);";
        try{
            Class.forName("com.mysql.jdbc.Driver");
        }
        catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con= DriverManager.getConnection(url,username,password);
            Statement st=con.createStatement();
            int aff=st.executeUpdate(query);
            if(aff>0){
                System.out.println("data Insert");
            }
            else{
                System.out.println("failed");
            }
            st.close();
            con.close();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
