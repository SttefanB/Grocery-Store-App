package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectare {

    private static final String URL = 
    "jdbc:mysql://localhost:3306/magazinalimentar?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "javauser";
    private static final String PASSWORD = "1234";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver MySQL incarcat cu succes!");
        } catch (ClassNotFoundException e) {
            System.out.println("Nu s-a putut incarca driverul MySQL.");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Eroare la conectarea cu baza de date!");
            e.printStackTrace();
            return null;
        }
    }
}