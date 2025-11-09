import org.junit.*;
import static org.junit.Assert.*;
import java.io.*;

public class UserformTest {
    
    private static final String TEST_FILE = "user.txt";
    
    @Before
    public void setUp() {
        limparArquivo();
    }
    
    @After
    public void tearDown() {
        limparArquivo();
    }
    
    /**
     * CT-USR-001: Sucesso - Cadastrar com dados válidos
     */
    @Test
    public void testCT_USR_001_CadastrarUsuarioComDadosValidos() {
        String numeroConta = "12345";
        String nome = "Beatriz Costa";
        String idade = "25";
        String estado = "Rio de Janeiro";
        String salario = "5000";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salario);
        
        assertEquals("Deveria salvar com sucesso", 1, resultado);
        assertTrue("Arquivo deveria ter sido criado", new File(TEST_FILE).exists());
    }
    
    /**
     * CT-USR-002: Falha - Campo obrigatório vazio (nome)
     */
    @Test
    public void testCT_USR_002_CadastrarUsuarioComNomeVazio() {
        String numeroConta = "12346";
        String nomeVazio = "";
        String idade = "25";
        String estado = "Sao Paulo";
        String salario = "4500";
        
        int resultado = UserDao.save(numeroConta, nomeVazio, idade, estado, salario);
        
        assertEquals("Sistema salva sem validar campos obrigatorios (BUG)", 1, resultado);
        assertFalse("Nome vazio deveria ser invalido", validarNome(nomeVazio));
    }
    
    /**
     * CT-USR-003: Falha - Idade fora do limite (menor que 16)
     */
    @Test
    public void testCT_USR_003_CadastrarUsuarioComIdadeMenor() {
        String numeroConta = "12347";
        String nome = "Carlos Junior";
        String idadeMenor = "15";
        String estado = "Minas Gerais";
        String salario = "3000";
        
        int resultado = UserDao.save(numeroConta, nome, idadeMenor, estado, salario);
        
        assertEquals("Sistema salva sem validar idade (BUG)", 1, resultado);
        assertFalse("Idade deveria ser invalida (menor que 16)", validarIdade(idadeMenor));
    }
    
    /**
     * CT-USR-004: Falha - Salário com valor não numérico
     */
    @Test
    public void testCT_USR_004_CadastrarUsuarioComSalarioInvalido() {
        String numeroConta = "12348";
        String nome = "Daniel Souza";
        String idade = "30";
        String estado = "Bahia";
        String salarioInvalido = "abc";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salarioInvalido);
        
        assertEquals("Sistema salva sem validar tipo do salario (BUG)", 1, resultado);
        assertFalse("Salario deveria ser invalido (nao numerico)", validarSalario(salarioInvalido));
    }
    
    @Test
    public void testCadastrarUsuarioComNome3Caracteres() {
        String numeroConta = "12349";
        String nome = "Ana";
        String idade = "20";
        String estado = "Ceara";
        String salario = "2500";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salario);
        
        assertEquals("Deveria salvar nome com 3 caracteres", 1, resultado);
        assertTrue("Nome com 3 caracteres e valido", validarNome(nome));
    }
    
    @Test
    public void testCadastrarUsuarioComIdade16() {
        String numeroConta = "12350";
        String nome = "Eduardo Lima";
        String idade = "16";
        String estado = "Parana";
        String salario = "1500";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salario);
        
        assertEquals("Deveria salvar idade 16", 1, resultado);
        assertTrue("Idade 16 e valida", validarIdade(idade));
    }
    
    @Test
    public void testCadastrarUsuarioComIdade100() {
        String numeroConta = "12351";
        String nome = "Francisco Alves";
        String idade = "100";
        String estado = "Pernambuco";
        String salario = "8000";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salario);
        
        assertEquals("Deveria salvar idade 100", 1, resultado);
        assertTrue("Idade 100 e valida", validarIdade(idade));
    }
    
    @Test
    public void testCadastrarUsuarioComSalarioZero() {
        String numeroConta = "12352";
        String nome = "Gabriela Santos";
        String idade = "22";
        String estado = "Goias";
        String salario = "0";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salario);
        
        assertEquals("Sistema salva sem validar salario minimo (BUG)", 1, resultado);
        assertFalse("Salario zero deveria ser invalido", validarSalario(salario));
    }
    
    @Test
    public void testCadastrarUsuarioComNomeCurto() {
        String numeroConta = "12353";
        String nomeCurto = "Ab";
        String idade = "30";
        String estado = "Sergipe";
        String salario = "3500";
        
        int resultado = UserDao.save(numeroConta, nomeCurto, idade, estado, salario);
        
        assertEquals("Sistema salva sem validar tamanho do nome (BUG)", 1, resultado);
        assertFalse("Nome deveria ser invalido (menos de 3 caracteres)", validarNome(nomeCurto));
    }
    
    @Test
    public void testCadastrarUsuarioComIdadeMaior() {
        String numeroConta = "12354";
        String nome = "Helena Rodrigues";
        String idadeMaior = "101";
        String estado = "Amazonas";
        String salario = "4000";
        
        int resultado = UserDao.save(numeroConta, nome, idadeMaior, estado, salario);
        
        assertEquals("Sistema salva sem validar idade maxima (BUG)", 1, resultado);
        assertFalse("Idade deveria ser invalida (maior que 100)", validarIdade(idadeMaior));
    }
    
    @Test
    public void testCadastrarUsuarioComSalarioNegativo() {
        String numeroConta = "12355";
        String nome = "Igor Silva";
        String idade = "28";
        String estado = "Roraima";
        String salarioNegativo = "-1000";
        
        int resultado = UserDao.save(numeroConta, nome, idade, estado, salarioNegativo);
        
        assertEquals("Sistema salva sem validar salario negativo (BUG)", 1, resultado);
        assertFalse("Salario negativo deveria ser invalido", validarSalario(salarioNegativo));
    }
    
    private boolean validarNome(String nome) {
        return nome != null && !nome.trim().isEmpty() && nome.length() >= 3 && nome.length() <= 50;
    }
    
    private boolean validarIdade(String idade) {
        try {
            int idadeNum = Integer.parseInt(idade);
            return idadeNum >= 16 && idadeNum <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    private boolean validarSalario(String salario) {
        try {
            double salarioNum = Double.parseDouble(salario);
            return salarioNum > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    private void limparArquivo() {
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
    }
}
