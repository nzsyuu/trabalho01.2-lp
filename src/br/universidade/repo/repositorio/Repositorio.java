package br.universidade.repo.repositorio;

public interface Repositorio {
    void adicionar(Object obj) throws NegocioException;
    void remover(String chave) throws NegocioException;
    Object buscar(String chave) throws NegocioException;
    Object[] listar() throws NegocioException;
}


