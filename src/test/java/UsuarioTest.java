import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class UsuarioTest {

    // ===== ATRIBUTOS =====

    @Test
    @DisplayName("Deve possuir os atributos nome e matricula")
    void testeAtributos() {
        assertDoesNotThrow(() -> Usuario.class.getDeclaredField("nome"));
        assertDoesNotThrow(() -> Usuario.class.getDeclaredField("matricula"));
    }

    // ===== CONSTRUTORES =====

    @Test
    @DisplayName("Deve possuir construtor vazio sem parametros")
    void testeConstrutorVazio() {
        Constructor<?> construtor = assertDoesNotThrow(() -> Usuario.class.getDeclaredConstructor());
        assertEquals(0, construtor.getParameterCount(), "Construtor vazio nao deve ter parametros");
    }

    @Test
    @DisplayName("Construtor com parametros deve atribuir todos os valores (nome e matricula)")
    void testeConstrutorCheio() {
        assertDoesNotThrow(() -> 
            Usuario.class.getDeclaredConstructor(String.class, String.class)
        );
        Usuario usuario = new Usuario("Maria", "2023002");
        assertEquals("Maria", usuario.getNome(), "Construtor deve atribuir this.nome");
        assertEquals("2023002", usuario.getMatricula(), "Construtor deve atribuir this.matricula");
    }

    // ===== GETTERS =====

    @Test
    @DisplayName("getNome deve retornar o nome do usuario")
    void testeGetNome() {
        Usuario usuario = new Usuario("Maria", "2023002");
        assertEquals("Maria", usuario.getNome());
    }

    @Test
    @DisplayName("getMatricula deve retornar a matricula do usuario")
    void testeGetMatricula() {
        Usuario usuario = new Usuario("Maria", "2023002");
        assertEquals("2023002", usuario.getMatricula());
    }

    // ===== SETTERS =====

    @Test
    @DisplayName("setNome deve alterar o nome do usuario")
    void testeSetNome() {
        Usuario usuario = new Usuario("Maria", "2023002");
        usuario.setNome("Carlos");
        assertEquals("Carlos", usuario.getNome());
    }

    @Test
    @DisplayName("setMatricula deve alterar a matricula do usuario")
    void testeSetMatricula() {
        Usuario usuario = new Usuario("Maria", "2023002");
        usuario.setMatricula("2023999");
        assertEquals("2023999", usuario.getMatricula());
    }
}
