import java.sql.*;
import java.sql.PreparedStatement;
public class PreparedstatementRetrivedate {
    static void main() {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String username="root";
        String password="2000@singot";
        String Query="select *from employees where name=?";
        try{
            Class.forName("com.mysql.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con= DriverManager.getConnection(url,username,password);
            PreparedStatement preparedStatement= con.prepareStatement(Query);
            preparedStatement.setString(1,"rishabh");
            ResultSet resultSet=preparedStatement.executeQuery();
            while(resultSet.next()){
                int id=resultSet.getInt("id");
                String name=resultSet.getString("name");
                String job_title=resultSet.getString("job_title");
                double salary=resultSet.getDouble("salary");
                System.out.println("Id:"+id);
                System.out.println("Name:"+name);
                System.out.println("job_title:"+job_title);
                System.out.println("Salary:"+salary);
            }
            resultSet.close();
            preparedStatement.close();
            con.close();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
