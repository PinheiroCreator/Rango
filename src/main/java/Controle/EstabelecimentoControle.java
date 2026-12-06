package Controle;

import Model.CategoriaEstabelecimento;
import Persistencia.IEstabelecimentoCRUD;
import Model.Estabelecimento;
import Model.Endereco;

public class EstabelecimentoControle {

    private final IEstabelecimentoCRUD estabelecimentoCRUD;

    public EstabelecimentoControle(IEstabelecimentoCRUD estabelecimentoCRUD) {this.estabelecimentoCRUD = estabelecimentoCRUD;}

    public void incluirEstabelecimento (String cnpj, String nomeFantasia, String razaoSocial, String telefone, String descricao, String categoria, boolean aberto) throws Exception {

        incluirEstabelecimento(cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto, null);
    }

    public void incluirEstabelecimento(String cnpj, String nomeFantasia, String razaoSocial,
            String telefone, String descricao, String categoria, boolean aberto, char[] senha) throws Exception {
        incluirEstabelecimento(cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto, senha, null);
    }

    public void incluirEstabelecimento(String cnpj, String nomeFantasia, String razaoSocial,
            String telefone, String descricao, String categoria, boolean aberto, char[] senha,
            Endereco endereco) throws Exception {
        validarEstabelecimento(cnpj, nomeFantasia, razaoSocial, telefone, descricao, categoria, aberto);
        if (senha != null && senha.length == 0) {
            throw new IllegalArgumentException("Informe uma senha.");
        }

        Estabelecimento estabelecimento = new Estabelecimento(0, nomeFantasia.trim(), razaoSocial.trim(),
                telefone.trim(), descricao == null ? "" : descricao.trim(), aberto,
                CategoriaEstabelecimento.valueOf(categoria.trim()), cnpj.trim());
        estabelecimento.setEndereco(endereco);
        estabelecimentoCRUD.incluir(estabelecimento, senha == null ? null : new String(senha));
    }

    public Estabelecimento autenticar(String cnpj, char[] senha) throws Exception {
        if (cnpj == null || cnpj.isBlank() || senha.length == 0) {
            return null;
        }
        return estabelecimentoCRUD.autenticar(cnpj.trim(), new String(senha));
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
