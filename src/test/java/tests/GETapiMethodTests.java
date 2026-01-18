package tests;

import org.junit.jupiter.api.Test;
import services.UserService;
import utils.factories.ServiceObjectFactoryImpl;
import utils.factories.UserServiceFactory;
import static data.UserServiceExpectedResults.*;
import static org.junit.jupiter.api.Assertions.*;

public class GETapiMethodTests {
    @Test
    public void getUserByIdStatuscodeTest(){
        ServiceObjectFactoryImpl<UserService> userServiceService =
                new ServiceObjectFactoryImpl<>(new UserServiceFactory());
        UserService userService = userServiceService.getObject();
        userService.getUserById(USER_ID_FOR_STATUSCODE_TEST);
        assertEquals(OK_STATUSCODE, userService.getStatusCode());
    }

    @Test
    public void getUsersStatuscodeTest(){
        ServiceObjectFactoryImpl<UserService> userServiceService =
                new ServiceObjectFactoryImpl<>(new UserServiceFactory());
        UserService userService = userServiceService.getObject();
        userService.getUsers();
        assertEquals(OK_STATUSCODE, userService.getStatusCode());
    }

    @Test
    public void getUsersByIdHeaderTest(){
        ServiceObjectFactoryImpl<UserService> userServiceService =
                new ServiceObjectFactoryImpl<>(new UserServiceFactory());
        UserService userService = userServiceService.getObject();
        userService.getUserById(USER_ID_FOR_HEADER_TEST);
        assertNotNull(userService.getHeader());
        assertEquals(CONTENT_TYPE_HEADER, userService.getHeader());
    }

    @Test
    public void getUsersHeaderTest(){
        ServiceObjectFactoryImpl<UserService> userServiceService =
                new ServiceObjectFactoryImpl<>(new UserServiceFactory());
        UserService userService = userServiceService.getObject();
        userService.getUsers();
        assertNotNull(userService.getHeader());
        assertEquals(CONTENT_TYPE_HEADER, userService.getHeader());
    }

    @Test
    public void getUsersLengthTest(){
        ServiceObjectFactoryImpl<UserService> userServiceService =
                new ServiceObjectFactoryImpl<>(new UserServiceFactory());
        UserService userService = userServiceService.getObject();
        userService.getUsers();
        assertEquals(NUMBER_OF_USERS, userService.getUsersLength());

    }










}
