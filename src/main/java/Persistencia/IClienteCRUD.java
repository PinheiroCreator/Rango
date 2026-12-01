package Persistencia;

import Model.Usuario;
import Model.Cliente;

public interface IClienteCRUD {

    void incluir(Usuario usuario) throws Exception;

    Cliente buscar(long id) throws Exception;

    Cliente buscarPorEmail(String email) throws Exception;

    boolean atualizar(Cliente cliente) throws Exception;

    boolean excluir(long id) throws Exception;

    boolean existeEmail(String email) throws Exception;

}
