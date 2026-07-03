# Sistema de Biblioteca

Projeto simples de sistema de biblioteca em Java com Maven e JUnit 5, desenvolvido para praticar testes unitarios.

---

## Requisitos

- [Java 17](https://www.oracle.com/java/technologies/downloads/#java17) ou superior
- [Maven 3.8+](https://maven.apache.org/download.cgi)

## Como rodar o projeto localmente

### 1. Clone o repositorio

```bash
git clone <url-do-repositorio>
cd SistemaBiblioteca
```

### 2. Compile o projeto

```bash
mvn compile
```

### 3. Execute os testes

```bash
mvn test
```

Para rodar com mais detalhes:

```bash
mvn test -X
```

Para limpar e rodar do zero:

```bash
mvn clean test
```

---

## Estrutura do projeto

```
SistemaBiblioteca/
├── pom.xml                          # Configuracao do Maven
├── src/
│   ├── App.java                     # Classe principal (main)
│   ├── Biblioteca.java              # Classe Biblioteca
│   ├── Emprestimo.java              # Classe Emprestimo
│   ├── Livro.java                   # Classe Livro
│   ├── Usuario.java                 # Classe Usuario
│   └── test/java/
│       ├── BibliotecaTest.java      # Testes da Biblioteca
│       ├── EmprestimoTest.java      # Testes do Emprestimo
│       ├── LivroTest.java           # Testes do Livro
│       └── UsuarioTest.java         # Testes do Usuario
```

---

## Como realizar os testes

### Rodar todos os testes

```bash
mvn test
```

### Rodar testes de uma classe especifica

```bash
mvn test -Dtest=UsuarioTest
mvn test -Dtest=LivroTest
mvn test -Dtest=EmprestimoTest
mvn test -Dtest=BibliotecaTest
```

### Rodar um teste individual

Use a sintaxe `NomeDaClasse#nomeDoMetodo`:

```bash
mvn test -Dtest=UsuarioTest#testeAtributos
mvn test -Dtest=LivroTest#testeConstrutorCheio
mvn test -Dtest=BibliotecaTest#testeAdicionarLivro
```

---

## Lista completa de testes

### UsuarioTest (7 testes)

| # | Nome do metodo | O que verifica |
|---|----------------|----------------|
| 1 | `testeAtributos` | Se existem os atributos `nome` e `matricula` |
| 2 | `testeConstrutorVazio` | Se existe construtor sem parametros |
| 3 | `testeConstrutorCheio` | Se o construtor `Usuario(String, String)` atribui todos os valores |
| 4 | `testeGetNome` | Se `getNome()` retorna o nome correto |
| 5 | `testeGetMatricula` | Se `getMatricula()` retorna a matricula correta |
| 6 | `testeSetNome` | Se `setNome()` altera o nome |
| 7 | `testeSetMatricula` | Se `setMatricula()` altera a matricula |

**Exemplo - rodar um teste do Usuario:**
```bash
mvn test -Dtest=UsuarioTest#testeConstrutorCheio
```

---

### LivroTest (13 testes)

| # | Nome do metodo | O que verifica |
|---|----------------|----------------|
| 1 | `testeAtributos` | Se existem os atributos `titulo`, `autor`, `isbn` e `disponivel` |
| 2 | `testeConstrutorVazio` | Se existe construtor sem parametros |
| 3 | `testeConstrutorCheio` | Se o construtor `Livro(String, String, String, boolean)` atribui todos os valores |
| 4 | `testeGetTitulo` | Se `getTitulo()` retorna o titulo correto |
| 5 | `testeGetAutor` | Se `getAutor()` retorna o autor correto |
| 6 | `testeGetIsbn` | Se `getIsbn()` retorna o ISBN correto |
| 7 | `testeIsDisponivel` | Se `isDisponivel()` retorna a disponibilidade |
| 8 | `testeSetTitulo` | Se `setTitulo()` altera o titulo |
| 9 | `testeSetAutor` | Se `setAutor()` altera o autor |
| 10 | `testeSetIsbn` | Se `setIsbn()` altera o ISBN |
| 11 | `testeSetDisponivel` | Se `setDisponivel()` altera a disponibilidade |
| 12 | `testeEmprestar` | Se `emprestar()` marca como indisponivel |
| 13 | `testeDevolver` | Se `devolver()` marca como disponivel |

**Exemplo - rodar um teste do Livro:**
```bash
mvn test -Dtest=LivroTest#testeEmprestar
```

---

### EmprestimoTest (11 testes)

| # | Nome do metodo | O que verifica |
|---|----------------|----------------|
| 1 | `testeAtributos` | Se existem os atributos `livro`, `usuario` e `dataEmprestimo` |
| 2 | `testeConstrutorVazio` | Se existe construtor sem parametros |
| 3 | `testeConstrutorCheio` | Se o construtor `Emprestimo(Livro, Usuario, LocalDate)` atribui todos os valores |
| 4 | `testeGetLivro` | Se `getLivro()` retorna o livro correto |
| 5 | `testeGetUsuario` | Se `getUsuario()` retorna o usuario correto |
| 6 | `testeGetDataEmprestimo` | Se `getDataEmprestimo()` retorna a data correta |
| 7 | `testeSetLivro` | Se `setLivro()` altera o livro |
| 8 | `testeSetUsuario` | Se `setUsuario()` altera o usuario |
| 9 | `testeSetDataEmprestimo` | Se `setDataEmprestimo()` altera a data |
| 10 | `testeRealizarEmprestimo` | Se `realizarEmprestimo()` marca livro como indisponivel e atualiza a data |
| 11 | `testeFinalizarEmprestimo` | Se `finalizarEmprestimo()` marca livro como disponivel |

**Exemplo - rodar um teste do Emprestimo:**
```bash
mvn test -Dtest=EmprestimoTest#testeRealizarEmprestimo
```

---

### BibliotecaTest (8 testes)

| # | Nome do metodo | O que verifica |
|---|----------------|----------------|
| 1 | `testeAtributos` | Se existem os atributos `nome` e `livros` |
| 2 | `testeConstrutorVazio` | Se existe construtor sem parametros |
| 3 | `testeConstrutorCheio` | Se o construtor `Biblioteca(String, List)` atribui todos os valores |
| 4 | `testeGetNome` | Se `getNome()` retorna o nome correto |
| 5 | `testeGetLivros` | Se `getLivros()` retorna a lista de livros |
| 6 | `testeAdicionarLivro` | Se `adicionarLivro()` adiciona um livro |
| 7 | `testeRemoverLivro` | Se `removerLivro()` remove um livro |
| 8 | `testeListarLivros` | Se `listarLivros()` retorna todos os livros |

**Exemplo - rodar um teste da Biblioteca:**
```bash
mvn test -Dtest=BibliotecaTest#testeAdicionarLivro
```

---

## Classes do dominio

### Livro
- **Atributos:** `titulo`, `autor`, `isbn`, `disponivel`
- **Construtores:** vazio e `Livro(String titulo, String autor, String isbn, boolean disponivel)`
- **Metodos:** `emprestar()`, `devolver()`

### Usuario
- **Atributos:** `nome`, `matricula`
- **Construtores:** vazio e `Usuario(String nome, String matricula)`

### Biblioteca
- **Atributos:** `nome`, `livros`
- **Construtores:** vazio e `Biblioteca(String nome, List<Livro> livros)`
- **Metodos:** `adicionarLivro()`, `removerLivro()`, `listarLivros()`

### Emprestimo
- **Atributos:** `livro`, `usuario`, `dataEmprestimo`
- **Construtores:** vazio e `Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo)`
- **Metodos:** `realizarEmprestimo()`, `finalizarEmprestimo()`

---

## Tecnologias utilizadas

- Java 17
- Maven
- JUnit 5.10.2
