package cadastroapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static final String URL = "jdbc:mysql://localhost:3306/appcadastro?useSSL=false&serverTimezone=UTC"; 
    private static final String USER = "root";
    private static final String PASS = "38577894Weverton"; 

    public static Connection getConnection() throws SQLException {
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver não encontrado! Verifique se adicionou o JAR nas Libraries.");
        }
    }
}