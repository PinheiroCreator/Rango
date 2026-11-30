package Controle;

import Persistencia.IClienteCRUD;
import Model.Usuario;

public class UsuarioControle {

    private final IClienteCRUD crud;

    public UsuarioControle(IClienteCRUD crud) {
        this.crud = crud;
    }

    public void incluirCliente(String nome, String cpf, String email, String telefone) throws Exception {

        validarCliente(nome, cpf, email, telefone);

        crud.incluir(new Usuario(0, cpf.trim(), nome.trim(), email.trim(), telefone.trim()));
    }

    public boolean emailCadastrado(String email) throws Exception {
        validarEmail(email);
        return crud.existeEmail(email.trim());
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
