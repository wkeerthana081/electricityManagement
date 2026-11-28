
import java.sql.*;
import java.util.Scanner;

public class d6t12 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/D6T11";
        String username = "root";
        String password = "keerthu@8889";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database connected");

            Scanner sc = new Scanner(System.in);

            System.out.println("\nAll electricity details:");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM billManage"
            );

            while (rs.next()) {

                System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getInt("units_consumed") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getString("payment_status")
                );
            }

            System.out.println("Enter bill id:");
            int id = sc.nextInt();

            String query = "select * from billManage where bill_id = ?";

            PreparedStatement ps  = con.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs1 = ps.executeQuery();

            if (rs1.next()) {

                System.out.println("\nBill Found!");

                System.out.println("Bill ID: " + rs1.getInt("bill_id"));
                System.out.println("Customer Name: " + rs1.getString("customer_name"));
                System.out.println("Units Consumed: " + rs1.getInt("units_consumed"));
                System.out.println("Amount: " + rs1.getDouble("amount"));
                System.out.println("Payment Status: " + rs1.getString("payment_status"));

            }
            else {
                System.out.println("Bill not found!");
            }

            System.out.println("\nCustomers who consumed more than 200 units:");

            Statement st2 = con.createStatement();

            ResultSet rs2 = st.executeQuery(
                "SELECT * FROM billManage WHERE units_consumed > 200"
            );

            while (rs.next()) {

                System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getInt("units_consumed") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getString("payment_status")
                );
            }

            
            String query1 = "UPDATE billManage SET payment_status = 'Paid' WHERE bill_id = ?";

            PreparedStatement ps3 = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment updated successfully!");
            } else {
                System.out.println("Bill ID not found!");
            }

            String query2 = "SELECT SUM(amount) FROM billManage WHERE payment_status = 'Unpaid'";

            Statement st4 = con.createStatement();

            ResultSet rs4 = st.executeQuery(query);

            if (rs.next()) {
                System.out.println("Total Unpaid Bill Amount: " + rs.getDouble(1));
            }

            con.close();
            sc.close();

        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
