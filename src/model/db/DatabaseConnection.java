package model.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String url = "jdbc:postgresql://localhost:5432/bank_db";
    private static final String user = "postgres";
    private static final String pass = "Raz@0205";

    public static Connection getInstance() {
        try{
            return DriverManager.getConnection(url, user, pass);
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

        return null;
    }
}
