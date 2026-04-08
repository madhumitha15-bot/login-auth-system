import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginServiceTest {

    LoginService service = new LoginService();

    @Test
    void testValidLogin() {
        assertTrue(service.validateLogin("admin", "1234"));
    }

    @Test
    void testInvalidUsername() {
        assertFalse(service.validateLogin("user", "1234"));
    }

    @Test
    void testInvalidPassword() {
        assertFalse(service.validateLogin("admin", "wrong"));
    }
}