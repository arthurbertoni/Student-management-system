import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;
import org.junit.runner.Description;
import java.util.*;

/**
 * Runner principal para executar todos os testes
 * Este é o ponto de entrada para execução dos testes via linha de comando
 */
public class TestRunner {
    
    private static List<String> passedTests = new ArrayList<>();
    private static List<String> failedTests = new ArrayList<>();
    
    public static void main(String[] args) {
        System.out.println("=======================================================");
        System.out.println("  EXECUTANDO TODOS OS TESTES DO SISTEMA");
        System.out.println("=======================================================\n");
        
        JUnitCore junit = new JUnitCore();
        junit.addListener(new RunListener() {
            @Override
            public void testFinished(Description description) {
                String testName = description.getMethodName() + " (" + description.getClassName() + ")";
                if (!failedTests.contains(testName)) {
                    passedTests.add(testName);
                }
            }
            
            @Override
            public void testFailure(Failure failure) {
                String testName = failure.getDescription().getMethodName() + " (" + failure.getDescription().getClassName() + ")";
                failedTests.add(testName);
            }
        });
        
        Result result = junit.run(AllTestsSuite.class);
        
        System.out.println("\n=======================================================");
        System.out.println("  LISTA DE TESTES EXECUTADOS");
        System.out.println("=======================================================\n");
        
        // Mostra testes que passaram
        System.out.println("✅ TESTES QUE PASSARAM (" + passedTests.size() + "):");
        System.out.println("-------------------------------------------------------");
        for (String test : passedTests) {
            System.out.println("  ✅ " + test);
        }
        
        // Mostra testes que falharam
        if (!failedTests.isEmpty()) {
            System.out.println("\n❌ TESTES QUE FALHARAM (" + failedTests.size() + "):");
            System.out.println("-------------------------------------------------------");
            for (String test : failedTests) {
                System.out.println("  ❌ " + test);
            }
        }
        
        System.out.println("\n=======================================================");
        System.out.println("  RESULTADOS DOS TESTES");
        System.out.println("=======================================================");
        System.out.println("Total de testes executados: " + result.getRunCount());
        System.out.println("Testes bem-sucedidos: " + (result.getRunCount() - result.getFailureCount()));
        System.out.println("Testes com falha: " + result.getFailureCount());
        System.out.println("Testes ignorados: " + result.getIgnoreCount());
        System.out.println("Tempo de execução: " + result.getRunTime() + "ms");
        
        if (result.getFailureCount() > 0) {
            System.out.println("\n=======================================================");
            System.out.println("  DETALHES DAS FALHAS");
            System.out.println("=======================================================");
            for (Failure failure : result.getFailures()) {
                System.out.println("\n❌ " + failure.getTestHeader());
                System.out.println("   " + failure.getMessage());
                System.out.println("   " + failure.getTrace());
            }
        }
        
        System.out.println("\n=======================================================");
        if (result.wasSuccessful()) {
            System.out.println("  ✅ TODOS OS TESTES PASSARAM COM SUCESSO!");
        } else {
            System.out.println("  ❌ ALGUNS TESTES FALHARAM!");
        }
        System.out.println("=======================================================\n");
        
        // Exit com código apropriado (0 = sucesso, 1 = falha)
        System.exit(result.wasSuccessful() ? 0 : 1);
    }
}
