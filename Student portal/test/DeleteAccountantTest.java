import org.junit.*;
import static org.junit.Assert.*;
import java.io.*;

public class DeleteAccountantTest {
    
    private static final String TEST_FILE = "accountant.txt";
    
    @Before
    public void setUp() throws IOException {
        criarArquivoTeste();
    }
    
    @After
    public void tearDown() {
        limparArquivo();
    }
    
    /**
     * CT-DEL-001: Sucesso - Excluir contador existente
     */
    @Test
    public void testCT_DEL_001_ExcluirContadorExistente() {
        String nomeExistente = "joao";
        
        int resultado = AccountantDao.delete(nomeExistente);
        
        assertEquals(1, resultado);
    }
    
    /**
     * CT-DEL-002: Falha - Tentar excluir contador inexistente
     */
    @Test
    public void testCT_DEL_002_ExcluirContadorInexistente() {
        String nomeInexistente = "naoexiste";
        
        int resultado = AccountantDao.delete(nomeInexistente);
        
        assertEquals(0, resultado);
    }
    
    /**
     * CT-DEL-003: Falha - Campo de nome vazio
     */
    @Test
    public void testCT_DEL_003_ExcluirComNomeVazio() {
        String nomeVazio = "";
        
        int resultado = AccountantDao.delete(nomeVazio);
        
        assertEquals(0, resultado);
    }
    
    @Test
    public void testExcluirApenasRegistroCorreto() throws IOException {
        String nomeParaExcluir = "maria";
        
        int resultado = AccountantDao.delete(nomeParaExcluir);
        
        assertEquals(1, resultado);
        
        BufferedReader reader = new BufferedReader(new FileReader(TEST_FILE));
        String linha = reader.readLine();
        boolean encontrouJoao = false;
        boolean encontrouMaria = false;
        
        while (linha != null) {
            if (linha.contains("joao")) {
                encontrouJoao = true;
            }
            if (linha.contains("maria")) {
                encontrouMaria = true;
            }
            linha = reader.readLine();
        }
        reader.close();
        
        assertTrue(encontrouJoao);
        assertFalse(encontrouMaria);
    }
    
    @Test
    public void testExcluirUltimoRegistro() throws IOException {
        String ultimoNome = "pedro";
        
        int resultado = AccountantDao.delete(ultimoNome);
        
        assertEquals(1, resultado);
    }
    
    @Test
    public void testExcluirDeArquivoVazio() {
        AccountantDao.delete("joao");
        AccountantDao.delete("maria");
        AccountantDao.delete("pedro");
        
        int resultado = AccountantDao.delete("qualquernome");
        
        assertEquals(0, resultado);
    }
    
    @Test
    public void testExcluirComMaiusculas() {
        String nomeComMaiusculas = "JOAO";
        
        int resultado = AccountantDao.delete(nomeComMaiusculas);
        
        assertEquals(0, resultado);
    }
    
    private void criarArquivoTeste() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(TEST_FILE, false));
        writer.write("joao senha123 joao@test.com 30 Sao_Paulo 11999999999");
        writer.newLine();
        writer.write("maria senha456 maria@test.com 25 Rio_de_Janeiro 21988888888");
        writer.newLine();
        writer.write("pedro senha789 pedro@test.com 35 Belo_Horizonte 31977777777");
        writer.close();
    }
    
    private void limparArquivo() {
        File file = new File(TEST_FILE);
        if (file.exists()) {
            file.delete();
        }
    }
}
