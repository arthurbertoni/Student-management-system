import org.junit.*;
import static org.junit.Assert.*;
import java.io.*;

/**
 * Testes para AccountantLogin baseados no RELATORIO_TESTES_CONSOLIDADO.md
 * Testa a validação usando AccountantDao.validate()
 */
public class AccountantLoginTest {
    
    private static final String TEST_FILE = "accountant.txt";
    
    @Before
    public void setUp() throws IOException {
        // Cria um arquivo de teste com dados de accountant para testes
        criarArquivoTeste();
    }
    
    @After
    public void tearDown() {
        // Limpa o arquivo de teste
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
    }
    
    /**
     * CT-ACC-L-001: Sucesso - Login com credenciais válidas
     */
    @Test
    public void testCT_ACC_L_001_LoginComCredenciaisValidas() {
        // Arrange
        String nome = "joao";
        String senha = "senha123";
        
        // Act
        boolean resultado = AccountantDao.validate(nome, senha);
        
        // Assert
        assertTrue("Login deveria ser bem-sucedido com credenciais válidas", resultado);
    }
    
    /**
     * CT-ACC-L-002: Falha - Senha incorreta
     */
    @Test
    public void testCT_ACC_L_002_LoginComSenhaIncorreta() {
        // Arrange
        String nome = "joao";
        String senhaErrada = "senhaerrada";
        
        // Act
        boolean resultado = AccountantDao.validate(nome, senhaErrada);
        
        // Assert
        assertFalse("Login deveria falhar com senha incorreta", resultado);
    }
    
    /**
     * CT-ACC-L-003: Falha - Nome de usuário não cadastrado
     */
    @Test
    public void testCT_ACC_L_003_LoginComUsuarioNaoCadastrado() {
        // Arrange
        String nomeInexistente = "naoexiste";
        String senha = "qualquersenha";
        
        // Act
        boolean resultado = AccountantDao.validate(nomeInexistente, senha);
        
        // Assert
        assertFalse("Login deveria falhar com usuário não cadastrado", resultado);
    }
    
    /**
     * CT-ACC-L-004: Falha - Campos vazios
     */
    @Test
    public void testCT_ACC_L_004_LoginComCamposVazios() {
        // Arrange
        String nomeVazio = "";
        String senhaVazia = "";
        
        // Act
        boolean resultado = AccountantDao.validate(nomeVazio, senhaVazia);
        
        // Assert
        assertFalse("Login deveria falhar com campos vazios", resultado);
    }
    
    // Métodos auxiliares
    
    private void criarArquivoTeste() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TEST_FILE, false))) {
            // Adiciona contadores de teste conforme esperado pelo relatório
            // Formato: nome senha email idade cidade contato
            writer.write("joao senha123 joao@test.com 30 Sao_Paulo 11999999999");
            writer.newLine();
            writer.write("maria senha456 maria@test.com 25 Rio_de_Janeiro 21988888888");
        }
    }
}
