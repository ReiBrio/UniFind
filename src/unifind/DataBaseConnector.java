/* Name: Briones, Kristian Drei A   Grade & Section: BSCS-2A 
 * File Title: DataBaseConnector            
 * File Function: Connects the Package to the unifind DB 
 * DB Info: Name (unifind) - Tables (iteminventory, studentinfo, studentreports)*/
package unifind;

import java.sql.*;

public class DataBaseConnector {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            String url = "jdbc:mysql://localhost:3306/unifind?useSSL=false&serverTimezone=UTC";
            String user = "root";    
            String pass = "";        
            return DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
