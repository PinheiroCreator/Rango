package Persistencia;

import Model.Usuario;
import Model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO implements IClienteCRUD {

    @Override
    public void incluir(Usuario usuario) throws Exception {
        String sql = "INSERT INTO Usuario(cpf,nome,email,telefone) VALUES(?,?,?,?) RETURNING id";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, usuario);
            try (ResultSet resultado = comando.executeQuery()) {
                resultado.next();
                usuario.setId(resultado.getLong("id"));
            }
        } catch (SQLException erro) {
            throw new Exception("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public boolean existeEmail(String email) throws SQLException {
        return buscarPorEmail(email) != null;
    }

    @Override
    public Cliente buscarPorEmail(String email) throws SQLException {
        String sql = "SELECT id, cpf, nome, email, telefone FROM usuario WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, email);
            return lerCliente(comando);
        }
    }

    @Override
    public Cliente buscar(long id) throws SQLException {
        String sql = "SELECT id, cpf, nome, email, telefone FROM usuario WHERE id = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, id);
            return lerCliente(comando);
        }
    }

    @Override
    public boolean atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE usuario SET cpf = ?, nome = ?, email = ?, telefone = ? WHERE id = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, cliente);
            comando.setLong(5, cliente.getId());
            return comando.executeUpdate() == 1;
        }
    }

    @Override
    public boolean excluir(long id) throws SQLException {
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement("DELETE FROM usuario WHERE id = ?")) {
            comando.setLong(1, id);
            return comando.executeUpdate() == 1;
        }
    }

    private void preencher(PreparedStatement comando, Usuario usuario) throws SQLException {
        comando.setString(1, usuario.getCpf());
        comando.setString(2, usuario.getNome());
        comando.setString(3, usuario.getEmail());
        comando.setString(4, usuario.getTelefone());
    }

    private Cliente lerCliente(PreparedStatement comando) throws SQLException {
        try (ResultSet resultado = comando.executeQuery()) {
            if (!resultado.next()) {
                return null;
            }
            return new Cliente(resultado.getLong("id"), resultado.getString("cpf"), resultado.getString("nome"),
                    resultado.getString("email"), resultado.getString("telefone"));
        }
    }
}
