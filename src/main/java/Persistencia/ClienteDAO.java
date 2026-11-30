package Persistencia;

import Model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO implements IClienteCRUD {

    @Override
    public void incluir(Usuario usuario) throws Exception {
        String sql = "INSERT INTO Usuario(cpf,nome,email,telefone) VALUES(?,?,?,?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, usuario.getCpf());
            comando.setString(2, usuario.getNome());
            comando.setString(3, usuario.getEmail());
            comando.setString(4, usuario.getTelefone());
            comando.executeUpdate();
        } catch (SQLException erro) {
            throw new Exception("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public boolean existeEmail(String email) throws SQLException {
        String sql = "SELECT 1 FROM Usuario WHERE LOWER(TRIM(email)) = LOWER(?) LIMIT 1";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, email);
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next();
            }
        }
    }
}
