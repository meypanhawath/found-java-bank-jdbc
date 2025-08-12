package model.repository;

import model.Account;
import model.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRepository {

//    private Connection connection;
//
//    public AccountRepository(Connection connection) {
//        this.connection = connection;
//    }

    public boolean existsByID (Integer id) throws SQLException {
        try (Connection connection = DatabaseConnection.getInstance()) {
            String sql = """
                    SELECT 1 FROM account
                    WHERE id = ?
                    """;

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
            }
        }
    }

    public void createAccount(Account account) throws SQLException{
        Connection connection = DatabaseConnection.getInstance();
        String sql = """
                INSERT INTO accounts (owner_name, balance)
                values (?, ?)
                """;

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, account.getOwnerName());
        ps.setDouble(2, account.getBalance());

        int rowsUpdated = ps.executeUpdate();

        if (rowsUpdated > 0) System.out.println("អបអរសាទរ ជោគជ័យហើយ");
        else System.out.println("ចូលរួមសោកស្ដាយ បរាជ័យ");

        connection.close();
        ps.close();
    }

    public Account findByID(Integer id) throws SQLException {

        if (!existsByID(id)) {
            System.out.println("Uesr not Exist!");
            return null;
        }

        try(Connection connection = DatabaseConnection.getInstance()){

            String sql = """
            SELECT * FROM accounts
            WHERE id = ?;
            """;
            try (PreparedStatement ps = connection.prepareStatement(sql)){
                ps.setInt(1, id);
                try(ResultSet rs = ps.executeQuery()){
                    Account account = new Account(
                            rs.getInt("id"),
                            rs.getString("owner_name"),
                            rs.getDouble("balance")
                    );
                    return account;
                }
            }
        }
    }
}




