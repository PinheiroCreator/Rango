package Persistencia;

import Model.Estabelecimento;
import java.lang.Exception;
import java.lang.*;
import java.sql.*;

public class EstabelecimentoDAO implements IEstabelecimentoCRUD {

    private Connection conexao = null;

    public EstabelecimentoDAO() throws Exception {

        try {

            conexao = conexaoBD.getConexao();
        }
            catch (java.lang.Exception erro) {
            throw  erro;
            }
    }

    @Override

    public void incluir(Estabelecimento objEstabelecimenrto) throws Exception {

        try {

            String sqlEstabelecimento = "INSERT INTO Estabelecimento(cnpj,nomeFantasia,razaoSocial,telefone,descricao,categoria) VALUES(?,?,?,?,?,?,)";
            PreparedStatement preparedStatement = conexao.prepareStatement(sqlEstabelecimento);

            preparedStatement.setString(1, objEstabelecimenrto.getCnpj());
            preparedStatement.setString(2, objEstabelecimenrto.getNomeFantasia());
            preparedStatement.setString(3, objEstabelecimenrto.getRazaoSocial());
            preparedStatement.setString(4, objEstabelecimenrto.getTelefone());
            preparedStatement.setString(5, objEstabelecimenrto.getDescricao());
            preparedStatement.setString(6, objEstabelecimenrto.getCategoria().name());

            preparedStatement.executeUpdate();
        }
            catch (SQLException erroSQL) {

            throw new Exception("SQL ERRO INCLUI: " + erroSQL.getMessage());
            }
    }
}
