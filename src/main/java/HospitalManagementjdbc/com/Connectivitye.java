package HospitalManagementjdbc.com;
import java.sql.*;

public class Connectivitye {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url="jdbc:mysql://127.0.0.1:3306/jpa";
        String user="root";
        String password="Pass@124";
     Class.forName("com.mysql.cj.jdbc.Driver");

     Connection connect=DriverManager.getConnection(url,user,password);

    }
}
