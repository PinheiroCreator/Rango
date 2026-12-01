package Model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Carrinho {

    public enum Produto {
        COMBINADO("Combinado de sushi · 24 peças", "59.90"),
        HOT_ROLL("Hot roll · 8 peças", "26.90"),
        TEMAKI("Temaki de salmão · 1 unidade", "31.90"),
        CALABRESA("Pizza Calabresa Grande · 8 pedaços", "48.90"),
        PORTUGUESA("Pizza Portuguesa Média · 6 pedaços", "44.90"),
        STROGONOFF("Pizza Strogonoff de Frango · 4 pedaços", "40.90");

        private final String nome;
        private final BigDecimal preco;

        Produto(String nome, String preco) {
            this.nome = nome;
            this.preco = new BigDecimal(preco);
        }

        public String getNome() {
            return nome;
        }

        public BigDecimal getPreco() {
            return preco;
        }
    }

    public static class Item {

        private final Produto produto;
        private final int quantidade;

        public Item(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
        }

        public Produto getProduto() {
            return produto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public BigDecimal getSubtotal() {
            return produto.getPreco().multiply(BigDecimal.valueOf(quantidade));
        }
    }

    private final Map<Produto, Integer> quantidades = new LinkedHashMap<>();

    public void adicionar(Produto produto) {
        int quantidade = quantidades.getOrDefault(produto, 0);
        quantidades.put(produto, quantidade + 1);
    }

    public void diminuir(Produto produto) {
        int quantidade = quantidades.getOrDefault(produto, 0);
        if (quantidade > 1) {
            quantidades.put(produto, quantidade - 1);
        } else {
            remover(produto);
        }
    }

    public void remover(Produto produto) {
        quantidades.remove(produto);
    }

    public List<Item> getItens() {
        List<Item> itens = new ArrayList<>();
        for (Map.Entry<Produto, Integer> entrada : quantidades.entrySet()) {
            itens.add(new Item(entrada.getKey(), entrada.getValue()));
        }
        return itens;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (Map.Entry<Produto, Integer> entrada : quantidades.entrySet()) {
            BigDecimal preco = entrada.getKey().getPreco();
            int quantidade = entrada.getValue();
            total = total.add(preco.multiply(BigDecimal.valueOf(quantidade)));
        }
        return total;
    }

    public BigDecimal finalizar() {
        if (quantidades.isEmpty()) {
            throw new IllegalStateException("O carrinho está vazio.");
        }
        BigDecimal valor = getTotal();
        quantidades.clear();
        return valor;
    }
}
