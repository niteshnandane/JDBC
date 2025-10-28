import java.sql.*;
import java.util.Scanner;
public class Prepared_statement_Insertdata {
    static void main() {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String username="root";
        String password="2000@singot";
        String sql="insert into employees(id,name,job_title,salary) values(?,?,?,?)";
        try{
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try{
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter Id:");
            int id=sc.nextInt();
            System.out.println("Enter Name:");
            String name=sc.next();
            System.out.println("Enter job Title:");
            String job_title=sc.next();
            System.out.println("Enter Salary");
            Double salary=sc.nextDouble();
            Connection con= DriverManager.getConnection(url,username,password);
            PreparedStatement preparedStatement= con.prepareStatement(sql);
            preparedStatement.setInt(1,id);
            preparedStatement.setString(2,name);
            preparedStatement.setString(3,job_title);
            preparedStatement.setDouble(4,salary);
            int aff=preparedStatement.executeUpdate();
            if(aff>0){
                System.out.println("data insert successfully");
            }
            preparedStatement.close(); con.close();
        }
        catch(SQLException e){
        System.out.println(e.getMessage());
    }}
}
