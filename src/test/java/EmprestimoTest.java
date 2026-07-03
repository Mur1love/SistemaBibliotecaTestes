import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Constructor;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class EmprestimoTest {

    // ===== ATRIBUTOS =====

    @Test
    @DisplayName("Deve possuir os atributos livro, usuario e dataEmprestimo")
    void testeAtributos() {
        assertDoesNotThrow(() -> Emprestimo.class.getDeclaredField("livro"));
        assertDoesNotThrow(() -> Emprestimo.class.getDeclaredField("usuario"));
        assertDoesNotThrow(() -> Emprestimo.class.getDeclaredField("dataEmprestimo"));
    }

    // ===== CONSTRUTORES =====

    @Test
    @DisplayName("Deve possuir construtor vazio sem parametros")
    void testeConstrutorVazio() {
        Constructor<?> construtor = assertDoesNotThrow(() -> Emprestimo.class.getDeclaredConstructor());
        assertEquals(0, construtor.getParameterCount(), "Construtor vazio nao deve ter parametros");
    }

    @Test
    @DisplayName("Construtor com parametros deve atribuir todos os valores (livro, usuario e dataEmprestimo)")
    void testeConstrutorCheio() {
        assertDoesNotThrow(() -> 
            Emprestimo.class.getDeclaredConstructor(Livro.class, Usuario.class, LocalDate.class)
        );
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        LocalDate data = LocalDate.of(2026, 6, 15);
        Emprestimo emprestimo = new Emprestimo(livro, usuario, data);
        assertEquals(livro, emprestimo.getLivro(), "Construtor deve atribuir this.livro");
        assertEquals(usuario, emprestimo.getUsuario(), "Construtor deve atribuir this.usuario");
        assertEquals(data, emprestimo.getDataEmprestimo(), "Construtor deve atribuir this.dataEmprestimo");
    }

    // ===== GETTERS =====

    @Test
    @DisplayName("getLivro deve retornar o livro do emprestimo")
    void testeGetLivro() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.now());
        assertEquals(livro, emprestimo.getLivro());
    }

    @Test
    @DisplayName("getUsuario deve retornar o usuario do emprestimo")
    void testeGetUsuario() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.now());
        assertEquals(usuario, emprestimo.getUsuario());
    }

    @Test
    @DisplayName("getDataEmprestimo deve retornar a data do emprestimo")
    void testeGetDataEmprestimo() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        LocalDate data = LocalDate.of(2026, 6, 15);
        Emprestimo emprestimo = new Emprestimo(livro, usuario, data);
        assertEquals(data, emprestimo.getDataEmprestimo());
    }

    // ===== SETTERS =====

    @Test
    @DisplayName("setLivro deve alterar o livro do emprestimo")
    void testeSetLivro() {
        Livro livro1 = new Livro("1984", "George Orwell", "9788557950153", true);
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", "9788535902772", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        Emprestimo emprestimo = new Emprestimo(livro1, usuario, LocalDate.now());

        emprestimo.setLivro(livro2);
        assertEquals(livro2, emprestimo.getLivro());
    }

    @Test
    @DisplayName("setUsuario deve alterar o usuario do emprestimo")
    void testeSetUsuario() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario1 = new Usuario("Maria", "2023002");
        Usuario usuario2 = new Usuario("João", "2023001");
        Emprestimo emprestimo = new Emprestimo(livro, usuario1, LocalDate.now());

        emprestimo.setUsuario(usuario2);
        assertEquals(usuario2, emprestimo.getUsuario());
    }

    @Test
    @DisplayName("setDataEmprestimo deve alterar a data do emprestimo")
    void testeSetDataEmprestimo() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.of(2026, 1, 10));

        LocalDate novaData = LocalDate.of(2026, 7, 20);
        emprestimo.setDataEmprestimo(novaData);
        assertEquals(novaData, emprestimo.getDataEmprestimo());
    }

    // ===== MÉTODOS =====

    @Test
    @DisplayName("realizarEmprestimo deve marcar o livro como indisponivel e atualizar a data")
    void testeRealizarEmprestimo() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.of(2020, 1, 1));

        emprestimo.realizarEmprestimo();

        assertFalse(livro.isDisponivel());
        assertEquals(LocalDate.now(), emprestimo.getDataEmprestimo());
    }

    @Test
    @DisplayName("finalizarEmprestimo deve marcar o livro como disponivel")
    void testeFinalizarEmprestimo() {
        Livro livro = new Livro("1984", "George Orwell", "9788557950153", true);
        Usuario usuario = new Usuario("Maria", "2023002");
        Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.now());

        emprestimo.realizarEmprestimo();
        assertFalse(livro.isDisponivel());

        emprestimo.finalizarEmprestimo();
        assertTrue(livro.isDisponivel());
    }
}
