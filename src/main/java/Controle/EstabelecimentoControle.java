package Controle;

import Model.CategoriaEstabelecimento;
import Persistencia.IEstabelecimentoCRUD;
import Model.Estabelecimento;

public class EstabelecimentoControle {

    private final IEstabelecimentoCRUD estabelecimentoCRUD;

    public EstabelecimentoControle(IEstabelecimentoCRUD estabelecimentoCRUD) {this.estabelecimentoCRUD = estabelecimentoCRUD;}

    private EstabelecimentoControle estabelecimentoControle;

    public void incluirEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, CategoriaEstabelecimento categoria, boolean aberto) throws Exception {

        validarEstabelecimento (cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto);

        estabelecimentoCRUD.incluir(new Estabelecimento(0, nomeFantasia.trim(), razaoSocial.trim(), telefone.trim(), descricao.trim(), aberto, categoria, cnpj.trim()));
    }

    public void validarEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, CategoriaEstabelecimento categoria, boolean aberto) {

        if (cnpj == null || cnpj.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o cnpj.");
        }
        if (nomeFantasia == null || nomeFantasia.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nomeFantasia.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o Telefone.");
        }

        if (descricao == null || !descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Escreva uma descrição!!.");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("Informe a categoria do estabelecimento!");
        }
        }
    }


