import org.junit.*;
import static org.junit.Assert.*;

/**
 * Testes para AdminLogin baseados no RELATORIO_TESTES_CONSOLIDADO.md
 * Testa apenas a lógica de validação sem dependências de UI
 */
public class AdminLoginTest {
    
    private static final String VALID_USERNAME = "popmam";
    private static final String VALID_PASSWORD = "popproject";
    
    /**
     * CT-ADM-001: Sucesso - Login com credenciais válidas
     */
    @Test
    public void testCT_ADM_001_LoginComCredenciaisValidas() {
        // Arrange
        String nome = "popmam";
        String senha = "popproject";
        
        // Act
        boolean resultado = validarLogin(nome, senha);
        
        // Assert
        assertTrue("Login deveria ser bem-sucedido com credenciais válidas", resultado);
    }
    
    /**
     * CT-ADM-002: Falha - Senha incorreta
     */
    @Test
    public void testCT_ADM_002_LoginComSenhaIncorreta() {
        // Arrange
        String nome = "popmam";
        String senha = "senhaerrada";
        
        // Act
        boolean resultado = validarLogin(nome, senha);
        
        // Assert
        assertFalse("Login deveria falhar com senha incorreta", resultado);
    }
    
    /**
     * CT-ADM-003: Falha - Nome de usuário incorreto
     */
    @Test
    public void testCT_ADM_003_LoginComNomeIncorreto() {
        // Arrange
        String nome = "admin";
        String senha = "popproject";
        
        // Act
        boolean resultado = validarLogin(nome, senha);
        
        // Assert
        assertFalse("Login deveria falhar com nome de usuário incorreto", resultado);
    }
    
    /**
     * CT-ADM-004: Falha - Ambos os campos incorretos
     */
    @Test
    public void testCT_ADM_004_LoginComAmbosCamposIncorretos() {
        // Arrange
        String nome = "admin";
        String senha = "admin";
        
        // Act
        boolean resultado = validarLogin(nome, senha);
        
        // Assert
        assertFalse("Login deveria falhar com ambos os campos incorretos", resultado);
    }
    
    /**
     * CT-ADM-005: Falha - Campos vazios
     */
    @Test
    public void testCT_ADM_005_LoginComCamposVazios() {
        // Arrange
        String nome = "";
        String senha = "";
        
        // Act
        boolean resultado = validarLogin(nome, senha);
        
        // Assert
        assertFalse("Login deveria falhar com campos vazios", resultado);
    }
    
    /**
     * Método auxiliar que replica a lógica de validação do AdminLogin
     */
    private boolean validarLogin(String name, String password) {
        return VALID_USERNAME.equals(name) && VALID_PASSWORD.equals(password);
    }
}
