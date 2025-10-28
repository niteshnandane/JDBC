import java.sql.*;
public class TransactionHandling {
    static void main() {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String username="root";
        String password="2000@singot";
        String withrownQuery="update accounts set balance=balance-? where account_number=?";
        String depositeQuery="update accounts set balance=balance+? where account_number=?";
        try{
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            con.setAutoCommit(false); // prevent automatic commit
           try {
               PreparedStatement withrown = con.prepareCall(withrownQuery);
               PreparedStatement deposite = con.prepareStatement(depositeQuery);
               withrown.setDouble(1, 500.00);
               withrown.setString(2, "acc123");
               deposite.setDouble(1, 500.00);
               deposite.setString(2, "acc456");
              int affwithrown= withrown.executeUpdate();
              int affdeposite= deposite.executeUpdate();
              if(affwithrown>0 && affdeposite>0) {
                  con.commit();
                  System.out.println("transaction Succesfully");
              }
              else{
                  con.rollback();
                  System.out.println("transaction failed");
              }
           }
           catch (SQLException e){
               System.out.println(e.getMessage());
           }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
