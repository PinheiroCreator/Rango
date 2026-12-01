package Persistencia;

import Model.Carrinho.Item;
import Model.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PedidoDAO {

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
