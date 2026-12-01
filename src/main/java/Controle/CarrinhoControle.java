package Controle;

import Model.Carrinho;
import Model.Carrinho.Item;
import Model.Carrinho.Produto;
import Model.Pedido;
import Persistencia.PedidoDAO;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;

public final class CarrinhoControle {

    private static final CarrinhoControle HANNA_SUSHI = new CarrinhoControle("Hanna Sushi");
    private static final CarrinhoControle PIZZARIA_SATURNO = new CarrinhoControle("Pizzaria Saturno");
    private final String loja;
    private final Carrinho carrinho = new Carrinho();

    private CarrinhoControle(String loja) {
        this.loja = loja;
    }

    public static CarrinhoControle hannaSushi() {
        return HANNA_SUSHI;
    }

    public static CarrinhoControle pizzariaSaturno() {
        return PIZZARIA_SATURNO;
    }

    public String getLoja() {
        return loja;
    }

    public void adicionar(Produto produto) {
        carrinho.adicionar(produto);
    }

    public void diminuir(Produto produto) {
        carrinho.diminuir(produto);
    }

    public void remover(Produto produto) {
        carrinho.remover(produto);
    }

    public List<Item> getItens() {
        return carrinho.getItens();
    }

    public BigDecimal getTotal() {
        return carrinho.getTotal();
    }

    public Pedido finalizar() throws SQLException {
        List<Item> itens = carrinho.getItens();
        if (itens.isEmpty()) {
            throw new IllegalStateException("O carrinho está vazio.");
        }
        BigDecimal total = carrinho.getTotal();
        long id = new PedidoDAO().incluir(new Pedido(0, loja, total, itens));
        carrinho.finalizar();
        return new Pedido(id, loja, total, itens);
    }
}
