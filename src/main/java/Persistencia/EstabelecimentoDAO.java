package Persistencia;

import Model.Estabelecimento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EstabelecimentoDAO implements IEstabelecimentoCRUD {

    @Override
    public void incluir(Estabelecimento estabelecimento) throws Exception {
        String sql = "INSERT INTO Estabelecimento(cnpj,nomeFantasia,razaoSocial,telefone,descricao,categoria) VALUES(?,?,?,?,?,?)";
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, estabelecimento.getCnpj());
            comando.setString(2, estabelecimento.getNomeFantasia());
            comando.setString(3, estabelecimento.getRazaoSocial());
            comando.setString(4, estabelecimento.getTelefone());
            comando.setString(5, estabelecimento.getDescricao());
            comando.setString(6, estabelecimento.getCategoria().name());
            comando.executeUpdate();
        } catch (SQLException erro) {
            throw new Exception("Falha ao salvar o cadastro no banco de dados.", erro);
        }
    }
}
