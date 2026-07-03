import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Constructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LivroTest {

    // ===== ATRIBUTOS =====

    @Test
    @DisplayName("Deve possuir os atributos titulo, autor, isbn e disponivel")
    void testeAtributos() {
        assertDoesNotThrow(() -> Livro.class.getDeclaredField("titulo"));
        assertDoesNotThrow(() -> Livro.class.getDeclaredField("autor"));
        assertDoesNotThrow(() -> Livro.class.getDeclaredField("isbn"));
        assertDoesNotThrow(() -> Livro.class.getDeclaredField("disponivel"));
    }

    // ===== CONSTRUTORES =====

    @Test
    @DisplayName("Deve possuir construtor vazio sem parametros")
    void testeConstrutorVazio() {
        Constructor<?> construtor = assertDoesNotThrow(() -> Livro.class.getDeclaredConstructor());
        assertEquals(0, construtor.getParameterCount(), "Construtor vazio nao deve ter parametros");
    }

    @Test
    @DisplayName("Construtor com parametros deve atribuir todos os valores (titulo, autor, isbn e disponivel)")
    void testeConstrutorCheio() {
        assertDoesNotThrow(() -> 
            Livro.class.getDeclaredConstructor(String.class, String.class, String.class, boolean.class)
        );
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        assertEquals("1984", livro.getTitulo(), "Construtor deve atribuir this.titulo");
        assertEquals("George Orwell", livro.getAutor(), "Construtor deve atribuir this.autor");
        assertEquals("9788557950153", livro.getIsbn(), "Construtor deve atribuir this.isbn");
        assertTrue(livro.isDisponivel(), "Construtor deve atribuir this.disponivel");
    }

    // ===== GETTERS =====

    @Test
    @DisplayName("getTitulo deve retornar o titulo do livro")
    void testeGetTitulo() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        assertEquals("1984", livro.getTitulo());
    }

    @Test
    @DisplayName("getAutor deve retornar o autor do livro")
    void testeGetAutor() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        assertEquals("George Orwell", livro.getAutor());
    }

    @Test
    @DisplayName("getIsbn deve retornar o isbn do livro")
    void testeGetIsbn() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        assertEquals("9788557950153", livro.getIsbn());
    }

    @Test
    @DisplayName("isDisponivel deve retornar a disponibilidade do livro")
    void testeIsDisponivel() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        assertTrue(livro.isDisponivel());
    }

    // ===== SETTERS =====

    @Test
    @DisplayName("setTitulo deve alterar o titulo do livro")
    void testeSetTitulo() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livro.setTitulo("A Revolucao dos Bichos");
        assertEquals("A Revolucao dos Bichos", livro.getTitulo());
    }

    @Test
    @DisplayName("setAutor deve alterar o autor do livro")
    void testeSetAutor() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livro.setAutor("Clarice Lispector");
        assertEquals("Clarice Lispector", livro.getAutor());
    }

    @Test
    @DisplayName("setIsbn deve alterar o isbn do livro")
    void testeSetIsbn() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livro.setIsbn("9788535902772");
        assertEquals("9788535902772", livro.getIsbn());
    }

    @Test
    @DisplayName("setDisponivel deve alterar a disponibilidade do livro")
    void testeSetDisponivel() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livro.setDisponivel(false);
        assertFalse(livro.isDisponivel());
    }

    // ===== MÉTODOS =====

    @Test
    @DisplayName("emprestar deve marcar o livro como indisponivel")
    void testeEmprestar() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        livro.emprestar();
        assertFalse(livro.isDisponivel());
    }

    @Test
    @DisplayName("devolver deve marcar o livro como disponivel")
    void testeDevolver() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", false);
        livro.devolver();
        assertTrue(livro.isDisponivel());
    }
}
