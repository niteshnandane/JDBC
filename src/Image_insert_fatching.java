import java.io.*;
import java.sql.*;
public class Image_insert_fatching {
    static void main() {
        String url="jdbc:mysql://localhost:3306/mydatabase";
        String username="root";
        String password="2000@singot";
       // String sql="insert into image_table(image_data) values(?)";
      //  String image_path="C:\\Users\\Dell\\Downloads\\im.jpg";
        String sql="select *from image_table where image_id=(?)";
        String folder_path="C:\\Users\\Dell\\Downloads\\fatch_image";

        try{
            Class.forName("com.mysql.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con= DriverManager.getConnection(url,username,password);
         /*   FileInputStream fileInputStream=new FileInputStream(image_path);
            byte[] imagedata=new byte[fileInputStream.available()];
            fileInputStream.read(imagedata);

            PreparedStatement preparedStatement= con.prepareStatement(sql);
            preparedStatement.setBytes(1,imagedata);
            int aff=preparedStatement.executeUpdate();
            if(aff>0){
                System.out.println("image Insert");
            }
            else {
                System.out.println("image inert failed");
            } */
            PreparedStatement preparedStatement= con.prepareStatement(sql);
            preparedStatement.setInt(1,1);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                byte[] image_data=resultSet.getBytes("image_data");
                String image_path=folder_path+"extractedImage.jpg";
                OutputStream outputStream=new FileOutputStream(image_path);
                outputStream.write(image_data);
                System.out.println("image retrive in folder");
            }
            else {
                System.out.println("image not found");
            }
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
