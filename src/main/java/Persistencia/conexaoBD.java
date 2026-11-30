package Persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexaoBD {

    private conexaoBD() {}

    public static Connection getConexao() throws SQLException {
        String url = System.getenv().getOrDefault("RANGO_DB_URL", "jdbc:postgresql://localhost:5432/Rango");
        String user = System.getenv().getOrDefault("RANGO_DB_USER", "pinheiro");
        String password = System.getenv().getOrDefault("RANGO_DB_PASSWORD", "maia");
        return DriverManager.getConnection(url, user, password);
    }
}
