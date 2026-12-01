package Model;

import Model.Carrinho.Item;
import java.math.BigDecimal;
import java.util.List;

public class Pedido {

    private final long id;
    private final String loja;
    private final BigDecimal total;
    private final List<Item> itens;

    public Pedido(long id, String loja, BigDecimal total, List<Item> itens) {
        this.id = id;
        this.loja = loja;
        this.total = total;
        this.itens = List.copyOf(itens);
    }

    public long getId() {
        return id;
    }

    public String getLoja() {
        return loja;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public List<Item> getItens() {
        return itens;
    }
}
