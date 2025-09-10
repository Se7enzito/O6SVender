package org.bernardo.o6svender.db;

import org.bukkit.ChatColor;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {

    public static void initializeDatabase() {
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            String createTableTransacoes = "CREATE TABLE IF NOT EXISTS transacoes (user_id TEXT PRIMARY KEY NOT NULL, item TEXT NOT NULL, quantidade INTEGER NOT NULL, preco REAL NOT NULL);";
            statement.executeUpdate(createTableTransacoes);

            System.out.println(ChatColor.GREEN + "Banco de dados criado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar a estrutura do banco de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
