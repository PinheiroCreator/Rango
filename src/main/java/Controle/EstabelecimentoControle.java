package Controle;

import Model.CategoriaEstabelecimento;
import Persistencia.IEstabelecimentoCRUD;
import Model.Estabelecimento;

public class EstabelecimentoControle {

    private final IEstabelecimentoCRUD estabelecimentoCRUD;

    public EstabelecimentoControle(IEstabelecimentoCRUD estabelecimentoCRUD) {this.estabelecimentoCRUD = estabelecimentoCRUD;}

    public void incluirEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, String categoria, boolean aberto) throws Exception {

        validarEstabelecimento (cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto);

        estabelecimentoCRUD.incluir(new Estabelecimento(0, nomeFantasia.trim(), razaoSocial.trim(), telefone.trim(), descricao == null ? "" : descricao.trim(), aberto, CategoriaEstabelecimento.valueOf(categoria.trim()), cnpj.trim()));
    }

    public void validarEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, String categoria, boolean aberto) {

        if (cnpj == null || cnpj.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o cnpj.");
        }
        if (nomeFantasia == null || nomeFantasia.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nomeFantasia.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o Telefone.");
        }

        if (razaoSocial == null || razaoSocial.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a razão social.");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe a categoria do estabelecimento!");
        }
        try {
            CategoriaEstabelecimento.valueOf(categoria.trim());
        } catch (IllegalArgumentException erro) {
            throw new IllegalArgumentException("Categoria de estabelecimento inválida.", erro);
        }
    }
}
