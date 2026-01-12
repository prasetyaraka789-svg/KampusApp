package form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KelasKoneksi {
    
    private static Connection conDB = null;
    
    public static Connection koneksiDB(){
        try {
            Class.forName("com.mysql.jdbc.Driver");   
            String url = "jdbc:mysql://localhost:3306/ayamkampoes";
            String user = "root";
            String pass = "";
            
            conDB = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi Sukses!");
            
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
        
        return conDB;
    }

    public static void main(String[] args) {
        koneksiDB();
    }
}
