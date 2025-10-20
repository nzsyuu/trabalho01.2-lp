package br.universidade.repo.app;

import br.universidade.repo.modelo.Aluno;
import br.universidade.repo.modelo.Livro;
import br.universidade.repo.repositorio.NegocioException;
import br.universidade.repo.repositorio.Repositorio;
import br.universidade.repo.repositorio.RepositorioAlunoArray;
import br.universidade.repo.repositorio.RepositorioLivroArray;

public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("  SISTEMA DE GERENCIAMENTO - REPOSITÓRIO COM INTERFACES");
        System.out.println("=".repeat(60));
        System.out.println();
        
        // Instanciar os repositórios
        Repositorio repositorioAlunos = new RepositorioAlunoArray();
        Repositorio repositorioLivros = new RepositorioLivroArray();
        
        // TESTES COM ALUNOS
        testarRepositorioAlunos(repositorioAlunos);
        
        System.out.println("\n" + "=".repeat(60) + "\n");
        
        // TESTES COM LIVROS
        testarRepositorioLivros(repositorioLivros);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  FIM DA DEMONSTRAÇÃO");
        System.out.println("=".repeat(60));
    }
    
    private static void testarRepositorioAlunos(Repositorio repo) {
        System.out.println(">>> TESTANDO REPOSITÓRIO DE ALUNOS <<<");
        System.out.println();
        
        try {
            // 1. ADICIONAR alunos
            System.out.println("--- [1] ADICIONANDO ALUNOS ---");
            Aluno aluno1 = new Aluno("João Silva", "2024001", "Engenharia de Software");
            Aluno aluno2 = new Aluno("Maria Santos", "2024002", "Ciência da Computação");
            Aluno aluno3 = new Aluno("Pedro Oliveira", "2024003", "Sistemas de Informação");
            
            repo.adicionar(aluno1);
            System.out.println("✓ Aluno adicionado: " + aluno1.getNome() + " - " + aluno1.getMatricula());
            
            repo.adicionar(aluno2);
            System.out.println("✓ Aluno adicionado: " + aluno2.getNome() + " - " + aluno2.getMatricula());
            
            repo.adicionar(aluno3);
            System.out.println("✓ Aluno adicionado: " + aluno3.getNome() + " - " + aluno3.getMatricula());
            
            // 2. LISTAR alunos
            System.out.println("\n--- [2] LISTANDO TODOS OS ALUNOS ---");
            Object[] alunos = repo.listar();
            if (alunos.length == 0) {
                System.out.println("Nenhum aluno cadastrado.");
            } else {
                for (int i = 0; i < alunos.length; i++) {
                    System.out.println((i + 1) + ". " + alunos[i]);
                }
            }
            
            // 3. BUSCAR aluno específico
            System.out.println("\n--- [3] BUSCANDO ALUNO POR MATRÍCULA ---");
            String matriculaBusca = "2024002";
            Object alunoEncontrado = repo.buscar(matriculaBusca);
            System.out.println("✓ Aluno encontrado com matrícula '" + matriculaBusca + "':");
            System.out.println("  " + alunoEncontrado);
            
            // 4. REMOVER aluno
            System.out.println("\n--- [4] REMOVENDO ALUNO ---");
            String matriculaRemover = "2024002";
            repo.remover(matriculaRemover);
            System.out.println("✓ Aluno com matrícula '" + matriculaRemover + "' removido com sucesso!");
            
            // 5. LISTAR novamente para confirmar remoção
            System.out.println("\n--- [5] LISTANDO ALUNOS APÓS REMOÇÃO ---");
            alunos = repo.listar();
            if (alunos.length == 0) {
                System.out.println("Nenhum aluno cadastrado.");
            } else {
                for (int i = 0; i < alunos.length; i++) {
                    System.out.println((i + 1) + ". " + alunos[i]);
                }
            }
            
            // 6. TESTE DE EXCEÇÃO: Tentar adicionar aluno duplicado
            System.out.println("\n--- [6] TESTANDO VALIDAÇÃO (MATRÍCULA DUPLICADA) ---");
            try {
                Aluno alunoDuplicado = new Aluno("João Clone", "2024001", "Engenharia");
                repo.adicionar(alunoDuplicado);
                System.out.println("✗ ERRO: Não deveria permitir matrícula duplicada!");
            } catch (NegocioException e) {
                System.out.println("✓ Validação funcionou: " + e.getMessage());
            }
            
            // 7. TESTE DE EXCEÇÃO: Buscar aluno inexistente
            System.out.println("\n--- [7] TESTANDO BUSCA DE ALUNO INEXISTENTE ---");
            try {
                repo.buscar("9999999");
                System.out.println("✗ ERRO: Deveria lançar exceção!");
            } catch (NegocioException e) {
                System.out.println("✓ Validação funcionou: " + e.getMessage());
            }
            
        } catch (NegocioException e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }
    
    private static void testarRepositorioLivros(Repositorio repo) {
        System.out.println(">>> TESTANDO REPOSITÓRIO DE LIVROS <<<");
        System.out.println();
        
        try {
            // 1. ADICIONAR livros
            System.out.println("--- [1] ADICIONANDO LIVROS ---");
            Livro livro1 = new Livro("Clean Code", "Robert C. Martin", "978-0132350884");
            Livro livro2 = new Livro("Design Patterns", "Gang of Four", "978-0201633610");
            Livro livro3 = new Livro("Refactoring", "Martin Fowler", "978-0201485677");
            
            repo.adicionar(livro1);
            System.out.println("✓ Livro adicionado: " + livro1.getTitulo() + " - " + livro1.getAutor());
            
            repo.adicionar(livro2);
            System.out.println("✓ Livro adicionado: " + livro2.getTitulo() + " - " + livro2.getAutor());
            
            repo.adicionar(livro3);
            System.out.println("✓ Livro adicionado: " + livro3.getTitulo() + " - " + livro3.getAutor());
            
            // 2. LISTAR livros
            System.out.println("\n--- [2] LISTANDO TODOS OS LIVROS ---");
            Object[] livros = repo.listar();
            if (livros.length == 0) {
                System.out.println("Nenhum livro cadastrado.");
            } else {
                for (int i = 0; i < livros.length; i++) {
                    System.out.println((i + 1) + ". " + livros[i]);
                }
            }
            
            // 3. BUSCAR livro específico
            System.out.println("\n--- [3] BUSCANDO LIVRO POR TÍTULO ---");
            String tituloBusca = "Design Patterns";
            Object livroEncontrado = repo.buscar(tituloBusca);
            System.out.println("✓ Livro encontrado com título '" + tituloBusca + "':");
            System.out.println("  " + livroEncontrado);
            
            // 4. REMOVER livro
            System.out.println("\n--- [4] REMOVENDO LIVRO ---");
            String tituloRemover = "Design Patterns";
            repo.remover(tituloRemover);
            System.out.println("✓ Livro com título '" + tituloRemover + "' removido com sucesso!");
            
            // 5. LISTAR novamente para confirmar remoção
            System.out.println("\n--- [5] LISTANDO LIVROS APÓS REMOÇÃO ---");
            livros = repo.listar();
            if (livros.length == 0) {
                System.out.println("Nenhum livro cadastrado.");
            } else {
                for (int i = 0; i < livros.length; i++) {
                    System.out.println((i + 1) + ". " + livros[i]);
                }
            }
            
            // 6. TESTE DE EXCEÇÃO: Tentar adicionar livro duplicado
            System.out.println("\n--- [6] TESTANDO VALIDAÇÃO (TÍTULO DUPLICADO) ---");
            try {
                Livro livroDuplicado = new Livro("Clean Code", "Outro Autor", "978-1111111111");
                repo.adicionar(livroDuplicado);
                System.out.println("✗ ERRO: Não deveria permitir título duplicado!");
            } catch (NegocioException e) {
                System.out.println("✓ Validação funcionou: " + e.getMessage());
            }
            
            // 7. TESTE DE EXCEÇÃO: Buscar livro inexistente
            System.out.println("\n--- [7] TESTANDO BUSCA DE LIVRO INEXISTENTE ---");
            try {
                repo.buscar("Livro Imaginário");
                System.out.println("✗ ERRO: Deveria lançar exceção!");
            } catch (NegocioException e) {
                System.out.println("✓ Validação funcionou: " + e.getMessage());
            }
            
        } catch (NegocioException e) {
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}


