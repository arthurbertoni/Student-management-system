import org.junit.*;
import static org.junit.Assert.*;
import java.io.*;

public class AccountantFormTest {
    
    private static final String TEST_FILE = "accountant.txt";
    
    @Before
    public void setUp() {
        limparArquivo();
    }
    
    @After
    public void tearDown() {
        limparArquivo();
    }
    
    /**
     * CT-ACC-F-001: Sucesso - Cadastrar com dados válidos
     */
    @Test
    public void testCT_ACC_F_001_CadastrarComDadosValidos() {
        String nome = "Carlos Silva";
        String senha = "Senha@123";
        String email = "carlos@email.com";
        String idade = "30";
        String cidade = "Sao Paulo";
        String contato = "11987654321";
        
        int resultado = AccountantDao.save(nome, senha, email, idade, cidade, contato);
        
        assertEquals("Deveria salvar com sucesso", 1, resultado);
        assertTrue("Arquivo deveria ter sido criado", new File(TEST_FILE).exists());
        assertTrue("Dados sao validos", validarDados(nome, senha, email, idade, cidade, contato));
    }
    
    /**
     * CT-ACC-F-002: Falha - Nome com menos de 3 caracteres
     */
    @Test
    public void testCT_ACC_F_002_CadastrarComNomeCurto() {
        String nomeCurto = "Al";
        String senha = "Senha@123";
        String email = "al@email.com";
        String idade = "25";
        String cidade = "Rio de Janeiro";
        String contato = "21987654321";
        
        int resultado = AccountantDao.save(nomeCurto, senha, email, idade, cidade, contato);
        
        assertEquals("Sistema salva sem validar tamanho do nome (BUG)", 1, resultado);
        assertFalse("Nome deveria ser invalido (menos de 3 caracteres)", validarNome(nomeCurto));
    }
    
    /**
     * CT-ACC-F-003: Falha - Idade menor que 18
     */
    @Test
    public void testCT_ACC_F_003_CadastrarComIdadeMenorQue18() {
        String nome = "Bruno Costa";
        String senha = "Senha@123";
        String email = "bruno@email.com";
        String idadeMenor = "17";
        String cidade = "Belo Horizonte";
        String contato = "31987654321";
        
        int resultado = AccountantDao.save(nome, senha, email, idadeMenor, cidade, contato);
        
        assertEquals("Sistema salva sem validar idade minima (BUG)", 1, resultado);
        assertFalse("Idade deveria ser invalida (menor que 18)", validarIdade(idadeMenor));
    }
    
    /**
     * CT-ACC-F-004: Falha - Campo obrigatório vazio
     */
    @Test
    public void testCT_ACC_F_004_CadastrarComCampoVazio() {
        String nomeVazio = "";
        String senha = "Senha@123";
        String email = "teste@email.com";
        String idade = "22";
        String cidade = "Curitiba";
        String contato = "41987654321";
        
        int resultado = AccountantDao.save(nomeVazio, senha, email, idade, cidade, contato);
        
        assertEquals("Sistema salva sem validar campos obrigatorios (BUG)", 1, resultado);
        assertFalse("Nome vazio deveria ser invalido", validarNome(nomeVazio));
    }
    
    /**
     * Teste adicional: Nome com 3 caracteres (limite mínimo)
     */
    @Test
    public void testCadastrarComNome3Caracteres() {
        String nome = "Ana";
        String senha = "Senha@123";
        String email = "ana@teste.com";
        String idade = "20";
        String cidade = "Curitiba";
        String contato = "41987654321";
        
        int resultado = AccountantDao.save(nome, senha, email, idade, cidade, contato);
        
        assertEquals("Deveria salvar nome com 3 caracteres", 1, resultado);
        assertTrue("Nome com 3 caracteres e valido", validarNome(nome));
    }
    
    /**
     * Teste adicional: Idade 18 (limite mínimo)
     */
    @Test
    public void testCadastrarComIdade18() {
        String nome = "Marcos Silva";
        String senha = "Senha@123";
        String email = "marcos@teste.com";
        String idade = "18";
        String cidade = "Belo Horizonte";
        String contato = "31987654321";
        
        int resultado = AccountantDao.save(nome, senha, email, idade, cidade, contato);
        
        assertEquals("Deveria salvar idade 18", 1, resultado);
        assertTrue("Idade 18 e valida", validarIdade(idade));
    }
    
    /**
     * Teste adicional: Senha curta (BUG)
     */
    @Test
    public void testCadastrarComSenhaCurta() {
        String nome = "Pedro Santos";
        String senhaCurta = "123";
        String email = "pedro@teste.com";
        String idade = "25";
        String cidade = "Salvador";
        String contato = "71999999999";
        
        int resultado = AccountantDao.save(nome, senhaCurta, email, idade, cidade, contato);
        
        assertEquals("Sistema salva sem validar senha (BUG)", 1, resultado);
        assertFalse("Senha deveria ser invalida (menos de 8 caracteres)", validarSenha(senhaCurta));
    }
    
    /**
     * Teste adicional: Email inválido (BUG)
     */
    @Test
    public void testCadastrarComEmailInvalido() {
        String nome = "Raquel Oliveira";
        String senha = "Senha@123";
        String emailInvalido = "emailinvalido";
        String idade = "28";
        String cidade = "Recife";
        String contato = "81988888888";
        
        int resultado = AccountantDao.save(nome, senha, emailInvalido, idade, cidade, contato);
        
        assertEquals("Sistema salva sem validar email (BUG)", 1, resultado);
        assertFalse("Email deveria ser invalido (sem @)", validarEmail(emailInvalido));
    }
    
    /**
     * Teste adicional: Contato inválido (BUG)
     */
    @Test
    public void testCadastrarComContatoInvalido() {
        String nome = "Lucas Martins";
        String senha = "Senha@123";
        String email = "lucas@teste.com";
        String idade = "32";
        String cidade = "Fortaleza";
        String contatoInvalido = "123";
        
        int resultado = AccountantDao.save(nome, senha, email, idade, cidade, contatoInvalido);
        
        assertEquals("Sistema salva sem validar contato (BUG)", 1, resultado);
        assertFalse("Contato deveria ser invalido (menos de 10 digitos)", validarContato(contatoInvalido));
    }
    
    private boolean validarDados(String nome, String senha, String email, String idade, String cidade, String contato) {
        return validarNome(nome) && validarSenha(senha) && validarEmail(email) && validarIdade(idade) && validarContato(contato);
    }
    
    private boolean validarNome(String nome) {
        return nome != null && !nome.trim().isEmpty() && nome.length() >= 3 && nome.length() <= 50;
    }
    
    private boolean validarSenha(String senha) {
        return senha != null && !senha.isEmpty() && senha.length() >= 8 && senha.length() <= 20;
    }
    
    private boolean validarEmail(String email) {
        return email != null && !email.isEmpty() && email.contains("@") && email.contains(".");
    }
    
    private boolean validarIdade(String idade) {
        try {
            int idadeNum = Integer.parseInt(idade);
            return idadeNum >= 18 && idadeNum <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    private boolean validarContato(String contato) {
        return contato != null && !contato.isEmpty() && contato.matches("\\d{10,11}");
    }
    
    private void limparArquivo() {
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
    }
}
