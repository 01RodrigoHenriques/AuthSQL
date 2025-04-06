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
public class Auth {

    public static boolean autenticar(String utilizadores, String password) {
        boolean autenticado = false;

        try {
// Carrega manualmente o driver SQLite (caso não esteja sendo carregado automaticamente)
            Class.forName("org.sqlite.JDBC");
            System.out.println("Driver carregado com sucesso!");

// Estabelece a conexão
            String dbUrl = "jdbc:sqlite:C:/Users/mysel/Documents/GitHub/TC1.P.1053/1711319-RodrigoHenriques/AuthSQL/auth.db";
            try (Connection connection = DriverManager.getConnection(dbUrl)) {
                String sql = "SELECT * FROM utilizadores WHERE username = ? AND password = ?";
                PreparedStatement pstmt = connection.prepareStatement(sql);
                pstmt.setString(1, utilizadores);
                pstmt.setString(2, password);
                ResultSet rs = pstmt.executeQuery();
                autenticado = rs.next(); // Verifica se há uma linha correspondente
            } catch (SQLException e) {
                System.out.println("Erro na conexão: " + e.getMessage());
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Erro ao carregar o driver: " + e.getMessage());
        }

        return autenticado;
    }
}
