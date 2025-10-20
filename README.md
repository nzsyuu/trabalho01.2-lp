# Sistema de Repositório com Interfaces

Projeto de gerenciamento de dados utilizando interfaces e múltiplas implementações em Java, desenvolvido para a disciplina de Linguagem de Programação.

## Estrutura do Projeto

```
src/
 └─ br/
    └─ universidade/
       └─ repo/
          ├─ app/
          │   └─ Main.java
          ├─ modelo/
          │   ├─ Aluno.java
          │   └─ Livro.java
          └─ repositorio/
              ├─ NegocioException.java
              ├─ Repositorio.java
              ├─ RepositorioAlunoArray.java
              └─ RepositorioLivroArray.java
```

## Objetivo

Implementar um sistema de repositório genérico usando a interface `Repositorio`, que é implementada por duas classes diferentes:
- `RepositorioAlunoArray`: gerencia alunos (chave: matrícula)
- `RepositorioLivroArray`: gerencia livros (chave: título)

## Características Técnicas

- **Sem uso de Generics**: a interface utiliza `Object` como tipo
- **Arrays nativos**: não utiliza `ArrayList` ou `HashMap`
- **Busca linear**: implementação simples e direta
- **Validações**: verifica duplicados, valores nulos e tipos incorretos
- **Exceções personalizadas**: `NegocioException` para tratamento de erros

## Como Compilar e Executar

### Compilação

```bash
cd src
javac br/universidade/repo/app/*.java
```

### Execução

```bash
java br.universidade.repo.app.Main
```

## Funcionalidades Demonstradas

O programa `Main` demonstra as seguintes operações para alunos e livros:

1. **Adicionar**: insere novos elementos no repositório
2. **Listar**: exibe todos os elementos cadastrados
3. **Buscar**: localiza elemento por chave (matrícula ou título)
4. **Remover**: exclui elemento do repositório
5. **Validações**: testa casos de erro (duplicados, inexistentes)

## Interface Repositorio

```java
public interface Repositorio {
    void adicionar(Object obj) throws NegocioException;
    void remover(String chave) throws NegocioException;
    Object buscar(String chave) throws NegocioException;
    Object[] listar() throws NegocioException;
}
```

## Modelo de Dados

### Aluno
- Nome
- Matrícula (chave única)
- Curso

### Livro
- Título (chave única)
- Autor
- ISBN
- Disponibilidade

## Tratamento de Erros

O sistema lança exceções em casos como:
- Tentativa de adicionar elemento com chave duplicada
- Busca ou remoção de elemento inexistente
- Valores nulos ou vazios
- Tipo de objeto incorreto

---

