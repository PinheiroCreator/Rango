package Persistencia;

import Model.Estabelecimento;

public interface IEstabelecimentoCRUD {

    void incluir(Estabelecimento estabelecimento) throws Exception;

    Estabelecimento buscar(long id) throws Exception;

    boolean atualizar(Estabelecimento estabelecimento) throws Exception;

    boolean excluir(long id) throws Exception;
}
