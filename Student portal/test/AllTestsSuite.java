import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

/**
 * Suíte de testes completa que executa todos os casos de teste
 */
@RunWith(Suite.class)
@SuiteClasses({
    AdminLoginTest.class,
    AccountantLoginTest.class,
    AccountantFormTest.class,
    UserformTest.class,
    DeleteAccountantTest.class
})
public class AllTestsSuite {
    // Esta classe permanece vazia
    // É usada apenas como holder para as anotações acima
}
