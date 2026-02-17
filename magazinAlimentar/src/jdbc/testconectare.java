package jdbc;

import java.sql.Connection;

public class testconectare {
    public static void main(String[] args) {
        System.out.println("Se încearcă conectarea la baza de date...");

        Connection conn = conectare.getConnection();

        if (conn != null) {
            System.out.println("Conectare reușită la baza de date!");
            try {
                conn.close();
                System.out.println("Conexiunea a fost închisă corect.");
            } catch (Exception e) {
                System.out.println("Eroare la închiderea conexiunii.");
                e.printStackTrace();
            }
        } else {
            System.out.println("Conectarea a eșuat!");
        }
    }
}
