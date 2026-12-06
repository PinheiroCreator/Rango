package Persistencia;

import Model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClienteDAO implements IClienteCRUD {

    private static final String CONSULTAR = """
            SELECT u.id, u.cpf, u.nome, u.email, u.telefone, e.id AS endereco_id,
                   e.rua, e.numero, e.bairro, e.cidade, e.estado, e.cep, e.complemento
            FROM usuario u LEFT JOIN endereco e ON e.usuario_id = u.id
            """;

    @Override
    public void incluir(Cliente cliente, String senha) throws Exception {
        String sql = "INSERT INTO usuario(cpf,nome,email,telefone,senha) VALUES(?,?,?,?,?) RETURNING id";
        try (Connection conexao = conexaoBD.getConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                preencher(comando, cliente);
                comando.setString(5, senha);
                long id;
                try (ResultSet resultado = comando.executeQuery()) {
                    resultado.next();
                    id = resultado.getLong("id");
                }
                EnderecoDAO.salvar(conexao, id, null, cliente.getEndereco());
                conexao.commit();
                cliente.setId(id);
            } catch (SQLException erro) {
                conexao.rollback();
                throw erro;
            }
        } catch (SQLException erro) {
            String estado = erro.getSQLState();
            if (estado != null && estado.startsWith("08")) {
                throw new IllegalArgumentException("Não foi possível conectar ao PostgreSQL. Confira se o serviço está ativo.", erro);
            }
            if ("23505".equals(estado)) {
                throw new IllegalArgumentException("Já existe um cadastro com esse CPF ou e-mail.", erro);
            }
            throw new SQLException("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public String buscarSenha(String email) throws SQLException {
        String sql = "SELECT senha FROM usuario WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, email);
            try (ResultSet resultado = comando.executeQuery()) {
                return resultado.next() ? resultado.getString(1) : null;
            }
        }
    }

    @Override
    public Cliente buscarPorEmail(String email) throws SQLException {
        String sql = CONSULTAR + "WHERE LOWER(TRIM(u.email)) = LOWER(?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, email);
            return lerCliente(comando);
        }
    }

    @Override
    public Cliente buscar(long id) throws SQLException {
        String sql = CONSULTAR + "WHERE u.id = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, id);
            return lerCliente(comando);
        }
    }

    @Override
    public boolean atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE usuario SET cpf = ?, nome = ?, email = ?, telefone = ? WHERE id = ?";
        try (Connection conexao = conexaoBD.getConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                preencher(comando, cliente);
                comando.setLong(5, cliente.getId());
                boolean atualizado = comando.executeUpdate() == 1;
                if (atualizado) {
                    EnderecoDAO.salvar(conexao, cliente.getId(), null, cliente.getEndereco());
                }
                conexao.commit();
                return atualizado;
            } catch (SQLException erro) {
                conexao.rollback();
                throw erro;
            }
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

    private void preencher(PreparedStatement comando, Cliente cliente) throws SQLException {
        comando.setString(1, cliente.getCpf());
        comando.setString(2, cliente.getNome());
        comando.setString(3, cliente.getEmail());
        comando.setString(4, cliente.getTelefone());
    }

    private Cliente lerCliente(PreparedStatement comando) throws SQLException {
        try (ResultSet resultado = comando.executeQuery()) {
            if (!resultado.next()) {
                return null;
            }
            Cliente cliente = new Cliente(resultado.getLong("id"), resultado.getString("cpf"), resultado.getString("nome"),
                    resultado.getString("email"), resultado.getString("telefone"));
            cliente.setEndereco(EnderecoDAO.ler(resultado));
            return cliente;
        }
    }
}
