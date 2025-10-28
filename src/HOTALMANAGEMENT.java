package JDBC;

import java.sql.*;
import java.util.Scanner;

public class HOTALMANAGEMENT {

    private static final String url = "jdbc:mysql://localhost:3306/hotal_db";

    private static final String username = "root";

    private static final String password = "2000@singot";


    static void main() {


        try {
            System.out.println("driver load");
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("failed");
        }


        try {
            Connection con = DriverManager.getConnection(url, username, password);

            while (true) {
                System.out.println("connect");
                System.out.println("HOTAL MANAGEMENT SYSTEM");
                Scanner sc = new Scanner(System.in);

                System.out.println("1. Reserve a Room");
                System.out.println("2. View Reservations");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Reserve Reservation");
                System.out.println("0. Exit");
                System.out.println("Choose an Option");
                int choise = sc.nextInt();
                switch (choise) {
                    case 1: {
                        reserveRoom(con, sc);
                        break;
                    }

                    case 2: {
                        viewReservation(con);
                        break;
                    }

                    case 3: {
                        getRoomNumber(con, sc);
                        break;
                    }

                    case 4: {
                        updateReservation(con, sc);
                        break;
                    }

                    case 5: {
                        deleteReservation(con, sc);
                        break;
                    }

                    case 0: {
                        exit();
                        con.close();
                    }
                    default:
                        System.out.println("invailid choise");

                }

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


        catch (InterruptedException e) { //used for exit()
            throw new RuntimeException(e);
        }
    }

    public static void  reserveRoom(Connection con,Scanner sc ) {

        try {
            System.out.println("Enter Guest Name");
            String guestName = sc.next();
            sc.nextLine();
            System.out.println("Enter Room Number");
            int roomNumber = sc.nextInt();
            System.out.println("Enter Contact Number");
            String conNumber = sc.next();

            String sql="insert into reservations(guest_name,room_number,contact_number) values('" + guestName +"' , "+ roomNumber +" , '"+ conNumber +"')";


            try (Statement st = con.createStatement()) {
                //  Statement st=con.createStatement();
                int af = st.executeUpdate(sql);

                if (af > 0) {
                    System.out.println("reservation Successfully");
                } else {
                    System.out.println("failed");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void viewReservation(Connection con) throws SQLException{
        String sql = "select  reservation_id, guest_name, room_number,contact_number, reservation_date  from reservations;";
        try( Statement st = con.createStatement();
             ResultSet res = st.executeQuery(sql)) {

            System.out.println("Current Reservation");
            System.out.println("*--------------------*------------------*-------------------*--------------------*-------------------------*");
            System.out.println("|   Reservation Id   |       Guest      |      Room Number  |    Contact Number  |   reservations_data     |");
            System.out.println("*--------------------*------------------*-------------------*--------------------*-------------------------*");
            while (res.next()) {
                int reservationId = res.getInt("reservation_id");
                String guestName = res.getString("guest_name");
                int roomNumber = res.getInt("room_number");
                String contactNumber = res.getString("contact_number");
                String reservationDate = res.getTimestamp("reservation_date").toString();


                // Formate and display the reservation data in a table-Like formate
                System.out.printf("|   %-15d  |   %-15s|     %-13d |  %-18s| %-18s   |\n",
                        reservationId, guestName, roomNumber, contactNumber, reservationDate);

            }
            System.out.println("------------------------------------------------------------------------------------------------------------");


        }

    }


    private static void getRoomNumber(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter reservation ID: ");
            int reservationId = scanner.nextInt();
            System.out.print("Enter guest name: ");
            String guestName = scanner.next();

            String sql = "SELECT room_number FROM reservations " +
                    "WHERE reservation_id = " + reservationId +
                    " AND guest_name = '" + guestName + "'";

            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                if (resultSet.next()) {
                    int roomNumber = resultSet.getInt("room_number");
                    System.out.println("Room number for Reservation ID " + reservationId +
                            " and Guest " + guestName + " is: " + roomNumber);
                } else {
                    System.out.println("Reservation not found for the given ID and guest name.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static void updateReservation(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter reservation ID to update: ");
            int reservationId = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            if (!reservationExists(connection, reservationId)) {
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            System.out.print("Enter new guest name: ");
            String newGuestName = scanner.nextLine();
            System.out.print("Enter new room number: ");
            int newRoomNumber = scanner.nextInt();
            System.out.print("Enter new contact number: ");
            String newContactNumber = scanner.next();

            String sql = "UPDATE reservations SET guest_name = '" + newGuestName + "', " +
                    "room_number = " + newRoomNumber + ", " +
                    "contact_number = '" + newContactNumber + "' " +
                    "WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);

                if (affectedRows > 0) {
                    System.out.println("Reservation updated successfully!");
                } else {
                    System.out.println("Reservation update failed.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteReservation(Connection connection, Scanner scanner) {
        try {
            System.out.print("Enter reservation ID to delete: ");
            int reservationId = scanner.nextInt();

            if (!reservationExists(connection, reservationId)) {
                System.out.println("Reservation not found for the given ID.");
                return;
            }

            String sql = "DELETE FROM reservations WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement()) {
                int affectedRows = statement.executeUpdate(sql);

                if (affectedRows > 0) {
                    System.out.println("Reservation deleted successfully!");
                } else {
                    System.out.println("Reservation deletion failed.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static boolean reservationExists(Connection connection, int reservationId) {
        try {
            String sql = "SELECT reservation_id FROM reservations WHERE reservation_id = " + reservationId;

            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                return resultSet.next(); // If there's a result, the reservation exists
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // Handle database errors as needed
        }
    }


    public static void exit() throws InterruptedException {
        System.out.print("Exiting System");
        int i = 5;
        while(i!=0){
            System.out.print(".");
            Thread.sleep(1000);
            i--;
        }
        System.out.println();
        System.out.println("ThankYou For Using Hotel Reservation System!!!");
    }




}
