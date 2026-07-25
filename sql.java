import java.sql.Connection;
import java.sql.DriverManager;

public class sql {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/goutham";
        String username = "root";
        String password = "carlos";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected Successfully!");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}