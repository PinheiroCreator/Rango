package Persistencia;

import Model.Usuario;

public interface IClienteCRUD {

    void incluir(Usuario usuario) throws Exception;

    boolean existeEmail(String email) throws Exception;

}
