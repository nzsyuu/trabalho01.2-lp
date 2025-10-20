package br.universidade.repo.repositorio;

import br.universidade.repo.modelo.Aluno;

public class RepositorioAlunoArray implements Repositorio {
    private Aluno[] alunos;
    private int tamanho;
    private static final int CAPACIDADE_INICIAL = 10;
    
    public RepositorioAlunoArray() {
        this.alunos = new Aluno[CAPACIDADE_INICIAL];
        this.tamanho = 0;
    }
    
    @Override
    public void adicionar(Object obj) throws NegocioException {
        if (obj == null) {
            throw new NegocioException("Aluno não pode ser nulo");
        }
        
        if (!(obj instanceof Aluno)) {
            throw new NegocioException("Objeto deve ser do tipo Aluno");
        }
        
        Aluno aluno = (Aluno) obj;
        
        if (aluno.getMatricula() == null || aluno.getMatricula().trim().isEmpty()) {
            throw new NegocioException("Matrícula não pode ser vazia");
        }
        
        // Verificar se já existe aluno com a mesma matrícula
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getMatricula().equals(aluno.getMatricula())) {
                throw new NegocioException("Já existe um aluno com a matrícula: " + aluno.getMatricula());
            }
        }
        
        if (tamanho >= alunos.length) {
            expandirArray();
        }
        
        alunos[tamanho] = aluno;
        tamanho++;
    }
    
    @Override
    public void remover(String chave) throws NegocioException {
        if (chave == null || chave.trim().isEmpty()) {
            throw new NegocioException("Matrícula não pode ser vazia");
        }
        
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getMatricula().equals(chave)) {
                // Deslocar elementos para a esquerda
                for (int j = i; j < tamanho - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }
                alunos[tamanho - 1] = null;
                tamanho--;
                return;
            }
        }
        
        throw new NegocioException("Aluno com matrícula '" + chave + "' não encontrado");
    }
    
    @Override
    public Object buscar(String chave) throws NegocioException {
        if (chave == null || chave.trim().isEmpty()) {
            throw new NegocioException("Matrícula não pode ser vazia");
        }
        
        for (int i = 0; i < tamanho; i++) {
            if (alunos[i].getMatricula().equals(chave)) {
                return alunos[i];
            }
        }
        
        throw new NegocioException("Aluno com matrícula '" + chave + "' não encontrado");
    }
    
    @Override
    public Object[] listar() throws NegocioException {
        Aluno[] resultado = new Aluno[tamanho];
        for (int i = 0; i < tamanho; i++) {
            resultado[i] = alunos[i];
        }
        return resultado;
    }
    
    private void expandirArray() {
        Aluno[] novoArray = new Aluno[alunos.length * 2];
        for (int i = 0; i < alunos.length; i++) {
            novoArray[i] = alunos[i];
        }
        alunos = novoArray;
    }
}


