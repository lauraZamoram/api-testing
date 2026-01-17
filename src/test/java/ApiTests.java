import objects.User;
import objects.Users;
import org.junit.jupiter.api.Test;
import services.UserService;
import utils.factories.ServiceObjectFactory;
import utils.factories.ServiceObjectFactoryImpl;
import utils.factories.UserFactory;

import static org.junit.jupiter.api.Assertions.*;

public class ApiTests {
    @Test
    public void getUserByIdStatuscodeTest(){
        UserService userService = new UserService();
        User[] user = userService.getUserById(1);
        assertEquals(200, userService.getStatusCode());
    }

    @Test
    public void getUsersStatuscodeTest(){
        UserService userService = new UserService();
        User[] users = userService.getUsers();
        assertEquals(200, userService.getStatusCode());
    }

    @Test
    public void getUsersByIdHeaderTest(){
        UserService userService = new UserService();
        User[] user = userService.getUserById(2);
        assertNotNull(userService.getHeader());
        assertEquals("application/json; charset=utf-8", userService.getHeader());
    }

    @Test
    public void getUsersHeaderTest(){
        UserService userService = new UserService();
        User[] users = userService.getUsers();
        assertNotNull(userService.getHeader());
        assertEquals("application/json; charset=utf-8", userService.getHeader());
    }

    @Test
    public void getUsersLengthTest(){
        UserService userService = new UserService();
        User[] users = userService.getUsers();
        assertEquals(10, userService.getUsersLength());

    }










}
