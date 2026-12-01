
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:sqlserver://DESKTOP-D7HE4L4:1433;"
            + "databaseName=QuanLySinhVien;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USER = "sa";

    // Thay bằng mật khẩu sa của bạn
    private static final String PASSWORD = "123456";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            System.out.println("Ket noi SQL Server thanh cong!");
            return conn;

        } catch (SQLException e) {
            System.out.println("Loi ket noi: " + e.getMessage());
            return null;
        }
    }
}
