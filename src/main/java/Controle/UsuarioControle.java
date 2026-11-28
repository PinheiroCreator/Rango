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

    private void validarCliente(String cpf, String nome, String telefone, String email) {

        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o cpf.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome.");
        }

        if (telefone == null || telefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o Telefone.");
        }

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Informe o email.");
        }
    }
}