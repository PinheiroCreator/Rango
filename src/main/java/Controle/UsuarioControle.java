package Controle;

import Persistencia.IClienteCRUD;
import Model.Cliente;
import Model.Endereco;

public class UsuarioControle {

    private final IClienteCRUD crud;

    public UsuarioControle(IClienteCRUD crud) {
        this.crud = crud;
    }

    public void cadastrarCliente(String nome, String cpf, String email, String telefone, char[] senha) throws Exception {
        cadastrarCliente(nome, cpf, email, telefone, senha, null);
    }

    public void cadastrarCliente(String nome, String cpf, String email, String telefone,
            char[] senha, Endereco endereco) throws Exception {
        validarCliente(nome, cpf, email, telefone);
        if (senha.length == 0) {
            throw new IllegalArgumentException("Informe uma senha.");
        }
        Cliente cliente = new Cliente(0, cpf.trim(), nome.trim(), email.trim(), telefone.trim());
        cliente.setEndereco(endereco);
        crud.incluir(cliente, new String(senha));
    }

    public boolean autenticar(String email, char[] senha) throws Exception {
        return new String(senha).equals(crud.buscarSenha(email.trim()));
    }

    private void validarCliente(String nome, String cpf, String email, String telefone) {

        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o cpf.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o Telefone.");
        }

        validarEmail(email);
    }

    private void validarEmail(String email) {
        String endereco = email == null ? "" : email.trim();
        int arroba = endereco.indexOf('@');
        if (arroba <= 0 || arroba != endereco.lastIndexOf('@') || arroba == endereco.length() - 1
                || endereco.contains(" ")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
    }
}
