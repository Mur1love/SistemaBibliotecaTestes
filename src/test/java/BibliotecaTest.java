import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BibliotecaTest {

    // ===== ATRIBUTOS =====

    @Test
    @DisplayName("Deve possuir os atributos nome e livros")
    void testeAtributos() {
        assertDoesNotThrow(() -> Biblioteca.class.getDeclaredField("nome"));
        assertDoesNotThrow(() -> Biblioteca.class.getDeclaredField("livros"));
    }

    // ===== CONSTRUTORES =====

    @Test
    @DisplayName("Deve possuir construtor vazio sem parametros")
    void testeConstrutorVazio() {
        Constructor<?> construtor = assertDoesNotThrow(() -> Biblioteca.class.getDeclaredConstructor());
        assertEquals(0, construtor.getParameterCount(), "Construtor vazio nao deve ter parametros");
    }

    @Test
    @DisplayName("Construtor com parametros deve atribuir todos os valores (nome e livros)")
    void testeConstrutorCheio() {
        assertDoesNotThrow(() -> 
            Biblioteca.class.getDeclaredConstructor(String.class, List.class)
        );
        List<Livro> livros = new ArrayList<>();
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livros.add(livro);
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);
        assertEquals("Biblioteca Central", biblioteca.getNome(), "Construtor deve atribuir this.nome");
        assertEquals(livros, biblioteca.getLivros(), "Construtor deve atribuir this.livros");
    }

    // ===== GETTERS =====

    @Test
    @DisplayName("getNome deve retornar o nome da biblioteca")
    void testeGetNome() {
        List<Livro> livros = new ArrayList<>();
        Biblioteca biblioteca = new Biblioteca("Biblioteca Municipal", livros);
        assertEquals("Biblioteca Municipal", biblioteca.getNome());
    }

    @Test
    @DisplayName("getLivros deve retornar a lista de livros")
    void testeGetLivros() {
        List<Livro> livros = new ArrayList<>();
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livros.add(livro);
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);
        assertEquals(1, biblioteca.getLivros().size());
    }

    // ===== MÉTODOS =====

    @Test
    @DisplayName("adicionarLivro deve adicionar um livro na lista")
    void testeAdicionarLivro() {
        List<Livro> livros = new ArrayList<>();
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        biblioteca.adicionarLivro(livro);
        assertTrue(biblioteca.getLivros().contains(livro));
    }

    @Test
    @DisplayName("removerLivro deve remover um livro da lista")
    void testeRemoverLivro() {
        List<Livro> livros = new ArrayList<>();
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        biblioteca.adicionarLivro(livro);
        biblioteca.removerLivro(livro);
        assertFalse(biblioteca.getLivros().contains(livro));
    }

    @Test
    @DisplayName("listarLivros deve retornar todos os livros adicionados")
    void testeListarLivros() {
        List<Livro> livros = new ArrayList<>();
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);
        Livro livro1 = new Livro("1984", "George Orwell", "9788557950153", true);
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", "9788535902772", true);
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        List<Livro> resultado = biblioteca.listarLivros();
        assertEquals(2, resultado.size());
        assertTrue(resultado.contains(livro1));
        assertTrue(resultado.contains(livro2));
    }
}
