
package util;
import java.sql.*;
public class DBconnection {
    private static String url="jdbc:mysql://localhost:3306/testdb";
    private static String username="root";
    private static String password="USE_YOUR_PASSWORD";

    public static Connection getConnection() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    url,
                    username,
                    password
            );
        }catch(Exception e){
            e.printStackTrace();
        }

//        try{
//            Connection connection=DriverManager.getConnection(url,username,password);
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }

        return null;
    }
}
