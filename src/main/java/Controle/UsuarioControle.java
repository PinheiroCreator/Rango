package Controle;

import Persistencia.IClienteCRUD;
import Model.Cliente;

public class UsuarioControle {

    private final IClienteCRUD crud;

    public UsuarioControle(IClienteCRUD crud) {
        this.crud = crud;
    }

    public void cadastrarCliente(String nome, String cpf, String email, String telefone, char[] senha) throws Exception {
        validarCliente(nome, cpf, email, telefone);
        if (senha.length == 0) {
            throw new IllegalArgumentException("Informe uma senha.");
        }
        Cliente cliente = new Cliente(0, cpf.trim(), nome.trim(), email.trim(), telefone.trim());
        crud.incluir(cliente, Senha.proteger(senha));
    }

    public boolean autenticar(String email, char[] senha) throws Exception {
        return Senha.confere(senha, crud.buscarSenhaHash(email.trim()));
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
