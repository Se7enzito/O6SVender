package org.bernardo.o6svender.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseAPI {

    public void insertVendaUser(String uuid, String item, int amount, double preco) {
        String sql = "INSERT INTO transacoes (user_id, item, quantidade, preco) VALUES (?, ?, ?, ?);";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, uuid);
            statement.setString(2, item);
            statement.setInt(3, amount);
            statement.setDouble(4, preco);

            statement.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
