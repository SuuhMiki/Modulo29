package br.com.suelen.dao.generic.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * @author Suelen
 * Criado em: 01/12/2025
 */
public class ConnectionFactory {

    private static Connection connection;
    private static final String DB_URL = "jdbc:sqlite:vendasdb.db";

    private ConnectionFactory(Connection connection){

    }

    public static Connection getConnection() throws SQLException {
        if(connection == null){
            connection = initConnection();
            createTableIfNotExists();
        } else if(connection != null && connection.isClosed()){
            connection =  initConnection();
            createTableIfNotExists();
        }
        return connection;
    }

    public static Connection initConnection(){
        try{
            // SQLite não precisa de usuário e senha
            return DriverManager.getConnection(DB_URL);
        }catch(SQLException e){
            throw  new RuntimeException(e);
        }
    }
    
    /**
     * Cria a tabela tb_cliente se ela não existir
     */
    private static void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS tb_cliente (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "codigo TEXT NOT NULL UNIQUE, " +
                     "nome TEXT NOT NULL)";
        
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

}
