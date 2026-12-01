package Persistencia;

import Model.Cliente;

public interface IClienteCRUD {

    void incluir(Cliente cliente, String senhaHash) throws Exception;

    String buscarSenhaHash(String email) throws Exception;

    Cliente buscar(long id) throws Exception;

    Cliente buscarPorEmail(String email) throws Exception;

    boolean atualizar(Cliente cliente) throws Exception;

    boolean excluir(long id) throws Exception;

}
