package br.universidade.repo.repositorio;

import br.universidade.repo.modelo.Livro;

public class RepositorioLivroArray implements Repositorio {
    private Livro[] livros;
    private int tamanho;
    private static final int CAPACIDADE_INICIAL = 10;
    
    public RepositorioLivroArray() {
        this.livros = new Livro[CAPACIDADE_INICIAL];
        this.tamanho = 0;
    }
    
    @Override
    public void adicionar(Object obj) throws NegocioException {
        if (obj == null) {
            throw new NegocioException("Livro não pode ser nulo");
        }
        
        if (!(obj instanceof Livro)) {
            throw new NegocioException("Objeto deve ser do tipo Livro");
        }
        
        Livro livro = (Livro) obj;
        
        if (livro.getTitulo() == null || livro.getTitulo().trim().isEmpty()) {
            throw new NegocioException("Título não pode ser vazio");
        }
        
        // Verificar se já existe livro com o mesmo título
        for (int i = 0; i < tamanho; i++) {
            if (livros[i].getTitulo().equals(livro.getTitulo())) {
                throw new NegocioException("Já existe um livro com o título: " + livro.getTitulo());
            }
        }
        
        if (tamanho >= livros.length) {
            expandirArray();
        }
        
        livros[tamanho] = livro;
        tamanho++;
    }
    
    @Override
    public void remover(String chave) throws NegocioException {
        if (chave == null || chave.trim().isEmpty()) {
            throw new NegocioException("Título não pode ser vazio");
        }
        
        for (int i = 0; i < tamanho; i++) {
            if (livros[i].getTitulo().equals(chave)) {
                // Deslocar elementos para a esquerda
                for (int j = i; j < tamanho - 1; j++) {
                    livros[j] = livros[j + 1];
                }
                livros[tamanho - 1] = null;
                tamanho--;
                return;
            }
        }
        
        throw new NegocioException("Livro com título '" + chave + "' não encontrado");
    }
    
    @Override
    public Object buscar(String chave) throws NegocioException {
        if (chave == null || chave.trim().isEmpty()) {
            throw new NegocioException("Título não pode ser vazio");
        }
        
        for (int i = 0; i < tamanho; i++) {
            if (livros[i].getTitulo().equals(chave)) {
                return livros[i];
            }
        }
        
        throw new NegocioException("Livro com título '" + chave + "' não encontrado");
    }
    
    @Override
    public Object[] listar() throws NegocioException {
        Livro[] resultado = new Livro[tamanho];
        for (int i = 0; i < tamanho; i++) {
            resultado[i] = livros[i];
        }
        return resultado;
    }
    
    private void expandirArray() {
        Livro[] novoArray = new Livro[livros.length * 2];
        for (int i = 0; i < livros.length; i++) {
            novoArray[i] = livros[i];
        }
        livros = novoArray;
    }
}


