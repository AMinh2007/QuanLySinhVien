
package quanlysinhvien;
import database.DBConnection;
import java.sql.Connection;

public class QuanLySinhVien {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

if (conn != null) {
    System.out.println("Database da san sang!");
    try {
        conn.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    }
    
}
