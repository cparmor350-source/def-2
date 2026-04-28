package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {

    public static Connection conectar() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sql",
                "root",
                ""
        );
    }
}