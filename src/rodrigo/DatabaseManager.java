/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rodrigo;

import java.sql.*;

/**
 *
 * @author myself
 */
public class DatabaseManager {
// local do arquivo .db 
    private static final String URL = "jdbc:sqlite:C:/Users/mysel/Documents/GitHub/TC1.P.1053/1711319-RodrigoHenriques/AuthSQL/utilizadores.db";

    public static Connection getConnection() {
        try {
// Conecta ao banco de dados SQLite
            Connection conn = DriverManager.getConnection(URL);
            return conn;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
        return null;
    }
}
