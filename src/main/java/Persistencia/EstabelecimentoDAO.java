package Persistencia;

import Model.Estabelecimento;
import Model.CategoriaEstabelecimento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class EstabelecimentoDAO implements IEstabelecimentoCRUD {

    private static final String CONSULTAR = """
            SELECT loja.id, loja.cnpj, loja.nomeFantasia, loja.razaoSocial, loja.telefone,
                   loja.descricao, loja.categoria, loja.aberto, e.id AS endereco_id,
                   e.rua, e.numero, e.bairro, e.cidade, e.estado, e.cep, e.complemento
            FROM estabelecimento loja LEFT JOIN endereco e ON e.estabelecimento_id = loja.id
            """;

    @Override
    public void incluir(Estabelecimento estabelecimento) throws Exception {
        incluir(estabelecimento, null);
    }

    @Override
    public void incluir(Estabelecimento estabelecimento, String senha) throws Exception {
        String sql = """
                INSERT INTO estabelecimento(cnpj,nomeFantasia,razaoSocial,telefone,descricao,categoria,aberto,senha)
                VALUES(?,?,?,?,?,?,?,?) RETURNING id
                """;
        try (Connection conexao = conexaoBD.getConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                preencher(comando, estabelecimento);
                comando.setString(8, senha);
                long id;
                try (ResultSet resultado = comando.executeQuery()) {
                    resultado.next();
                    id = resultado.getLong("id");
                }
                EnderecoDAO.salvar(conexao, null, id, estabelecimento.getEndereco());
                conexao.commit();
                estabelecimento.setId(id);
            } catch (SQLException erro) {
                conexao.rollback();
                throw erro;
            }
        } catch (SQLException erro) {
            throw new Exception("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public Estabelecimento buscar(long id) throws SQLException {
        String sql = CONSULTAR + "WHERE loja.id = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, id);
            return lerEstabelecimento(comando);
        }
    }

    @Override
    public Estabelecimento autenticar(String cnpj, String senha) throws SQLException {
        String sql = CONSULTAR + "WHERE loja.cnpj = ? AND loja.senha = ?";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, cnpj);
            comando.setString(2, senha);
            return lerEstabelecimento(comando);
        }
    }

    public boolean ativarSenha(String cnpj, String senha) throws SQLException {
        String sql = "UPDATE estabelecimento SET senha = ? WHERE cnpj = ? AND senha IS NULL";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, senha);
            comando.setString(2, cnpj);
            return comando.executeUpdate() == 1;
        }
    }

    private Estabelecimento lerEstabelecimento(PreparedStatement comando) throws SQLException {
        try (ResultSet resultado = comando.executeQuery()) {
            if (!resultado.next()) {
                return null;
            }
            Estabelecimento estabelecimento = new Estabelecimento(resultado.getLong("id"), resultado.getString("nomeFantasia"),
                    resultado.getString("razaoSocial"), resultado.getString("telefone"),
                    resultado.getString("descricao"), resultado.getBoolean("aberto"),
                    CategoriaEstabelecimento.valueOf(resultado.getString("categoria")), resultado.getString("cnpj"));
            estabelecimento.setEndereco(EnderecoDAO.ler(resultado));
            return estabelecimento;
        }
    }

    @Override
    public boolean atualizar(Estabelecimento estabelecimento) throws SQLException {
        String sql = """
                UPDATE estabelecimento SET cnpj = ?, nomeFantasia = ?, razaoSocial = ?, telefone = ?,
                    descricao = ?, categoria = ?, aberto = ? WHERE id = ?
                """;
        try (Connection conexao = conexaoBD.getConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement comando = conexao.prepareStatement(sql)) {
                preencher(comando, estabelecimento);
                comando.setLong(8, estabelecimento.getId());
                boolean atualizado = comando.executeUpdate() == 1;
                if (atualizado) {
                    EnderecoDAO.salvar(conexao, null, estabelecimento.getId(), estabelecimento.getEndereco());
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
             PreparedStatement comando = conexao.prepareStatement("DELETE FROM estabelecimento WHERE id = ?")) {
            comando.setLong(1, id);
            return comando.executeUpdate() == 1;
        }
    }

    private void preencher(PreparedStatement comando, Estabelecimento estabelecimento) throws SQLException {
        comando.setString(1, estabelecimento.getCnpj());
        comando.setString(2, estabelecimento.getNomeFantasia());
        comando.setString(3, estabelecimento.getRazaoSocial());
        comando.setString(4, estabelecimento.getTelefone());
        comando.setString(5, estabelecimento.getDescricao());
        comando.setString(6, estabelecimento.getCategoria().name());
        comando.setBoolean(7, estabelecimento.isAberto());
    }
}
