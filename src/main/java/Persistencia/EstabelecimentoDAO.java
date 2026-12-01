package Persistencia;

import Model.Estabelecimento;
import Model.CategoriaEstabelecimento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class EstabelecimentoDAO implements IEstabelecimentoCRUD {

    @Override
    public void incluir(Estabelecimento estabelecimento) throws Exception {
        String sql = "INSERT INTO Estabelecimento(cnpj,nomeFantasia,razaoSocial,telefone,descricao,categoria,aberto) VALUES(?,?,?,?,?,?,?) RETURNING id";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, estabelecimento);
            try (ResultSet resultado = comando.executeQuery()) {
                resultado.next();
                estabelecimento.setId(resultado.getLong("id"));
            }
        } catch (SQLException erro) {
            throw new Exception("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }

    @Override
    public Estabelecimento buscar(long id) throws SQLException {
        String sql = """
                SELECT id, cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto
                FROM estabelecimento WHERE id = ?
                """;
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, id);
            try (ResultSet resultado = comando.executeQuery()) {
                if (!resultado.next()) {
                    return null;
                }
                return new Estabelecimento(resultado.getLong("id"), resultado.getString("nomeFantasia"),
                        resultado.getString("razaoSocial"), resultado.getString("telefone"),
                        resultado.getString("descricao"), resultado.getBoolean("aberto"),
                        CategoriaEstabelecimento.valueOf(resultado.getString("categoria")), resultado.getString("cnpj"));
            }
        }
    }

    @Override
    public boolean atualizar(Estabelecimento estabelecimento) throws SQLException {
        String sql = """
                UPDATE estabelecimento SET cnpj = ?, nomeFantasia = ?, razaoSocial = ?, telefone = ?,
                    descricao = ?, categoria = ?, aberto = ? WHERE id = ?
                """;
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            preencher(comando, estabelecimento);
            comando.setLong(8, estabelecimento.getId());
            return comando.executeUpdate() == 1;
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
