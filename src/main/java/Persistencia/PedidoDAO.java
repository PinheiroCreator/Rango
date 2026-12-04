package Persistencia;

import Model.Carrinho.Item;
import Model.Pedido;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public record Resumo(long id, OffsetDateTime criadoEm, String itens, BigDecimal total, String status) {
    }

    public List<Resumo> listarDoEstabelecimento(long estabelecimentoId) throws SQLException {
        String sql = """
                SELECT p.id, p.criado_em, p.total, p.status,
                       string_agg(i.quantidade || ' × ' || i.produto, ', ' ORDER BY i.produto) AS itens
                FROM pedido p
                JOIN estabelecimento e ON e.id = ? AND lower(trim(p.loja)) = lower(trim(e.nomeFantasia))
                LEFT JOIN item_pedido i ON i.pedido_id = p.id
                WHERE NOT EXISTS (
                    SELECT 1 FROM estabelecimento outro
                    WHERE outro.id <> e.id AND lower(trim(outro.nomeFantasia)) = lower(trim(e.nomeFantasia))
                )
                GROUP BY p.id
                ORDER BY p.criado_em DESC, p.id DESC
                """;
        List<Resumo> pedidos = new ArrayList<>();
        try (Connection conexao = conexaoBD.getConexao();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setLong(1, estabelecimentoId);
            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    pedidos.add(new Resumo(resultado.getLong("id"),
                            resultado.getObject("criado_em", OffsetDateTime.class), resultado.getString("itens"),
                            resultado.getBigDecimal("total"), resultado.getString("status")));
                }
            }
        }
        return pedidos;
    }

    public long incluir(Pedido pedido) throws SQLException {
        String sqlPedido = "INSERT INTO pedido(loja, total) VALUES (?, ?) RETURNING id";
        String sqlItem = "INSERT INTO item_pedido(pedido_id, produto, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";

        try (Connection conexao = conexaoBD.getConexao()) {
            conexao.setAutoCommit(false);
            try (PreparedStatement comandoPedido = conexao.prepareStatement(sqlPedido);
                 PreparedStatement comandoItem = conexao.prepareStatement(sqlItem)) {
                comandoPedido.setString(1, pedido.getLoja());
                comandoPedido.setBigDecimal(2, pedido.getTotal());

                long id;
                try (ResultSet resultado = comandoPedido.executeQuery()) {
                    resultado.next();
                    id = resultado.getLong("id");
                }

                for (Item item : pedido.getItens()) {
                    comandoItem.setLong(1, id);
                    comandoItem.setString(2, item.getProduto().getNome());
                    comandoItem.setInt(3, item.getQuantidade());
                    comandoItem.setBigDecimal(4, item.getProduto().getPreco());
                    comandoItem.executeUpdate();
                }

                conexao.commit();
                return id;
            } catch (SQLException erro) {
                conexao.rollback();
                throw erro;
            }
        }
    }
}
