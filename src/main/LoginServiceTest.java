import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginServiceTest {

    LoginService service = new LoginService();

    @Test
    void testValidLogin() {
        assertTrue(service.validateLogin("admin", "1234"));
    }

    @Test
    void testInvalidLogin() {
        assertFalse(service.validateLogin("user", "wrong"));
    }
}