import java.sql.*;

public class InsertDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/company";
        String user = "root";
        String password = "carlos";

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "INSERT INTO employee(id,name) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 105);
            ps.setString(2, "Kumar");

            int rows = ps.executeUpdate();

            System.out.println(rows + " Row Inserted");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}