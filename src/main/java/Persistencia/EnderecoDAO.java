package Persistencia;

import Model.Endereco;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

final class EnderecoDAO {
    private EnderecoDAO() {
    }

    static void salvar(Connection conexao, Long usuarioId, Long estabelecimentoId, Endereco endereco)
            throws SQLException {
        if (endereco == null) {
            return;
        }

        String atualizar = """
                UPDATE endereco SET rua = ?, numero = ?, bairro = ?, cidade = ?, estado = ?, cep = ?,
                    complemento = ?
                WHERE usuario_id = ? OR estabelecimento_id = ?
                """;
        try (PreparedStatement comando = conexao.prepareStatement(atualizar)) {
            preencher(comando, endereco, usuarioId, estabelecimentoId);
            if (comando.executeUpdate() == 1) {
                return;
            }
        }

        String inserir = """
                INSERT INTO endereco (rua, numero, bairro, cidade, estado, cep, complemento,
                    usuario_id, estabelecimento_id)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (PreparedStatement comando = conexao.prepareStatement(inserir)) {
            preencher(comando, endereco, usuarioId, estabelecimentoId);
            comando.executeUpdate();
        }
    }

    private static void preencher(PreparedStatement comando, Endereco endereco,
            Long usuarioId, Long estabelecimentoId) throws SQLException {
        comando.setString(1, endereco.getRua());
        comando.setString(2, endereco.getNumero());
        comando.setString(3, endereco.getBairro());
        comando.setString(4, endereco.getCidade());
        comando.setString(5, endereco.getEstado());
        comando.setString(6, endereco.getCep());
        comando.setString(7, endereco.getComplemento());
        comando.setObject(8, usuarioId, Types.BIGINT);
        comando.setObject(9, estabelecimentoId, Types.BIGINT);
    }

    static Endereco ler(ResultSet resultado) throws SQLException {
        long id = resultado.getLong("endereco_id");
        if (resultado.wasNull()) {
            return null;
        }
        return new Endereco(id, resultado.getString("rua"), resultado.getString("numero"),
                resultado.getString("bairro"), resultado.getString("cidade"), resultado.getString("estado"),
                resultado.getString("cep"), resultado.getString("complemento"));
    }
}
