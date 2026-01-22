package tests;

import objects.User;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static services.UserService.*;
import static data.Messages.*;

import services.UserService;
import utils.factories.UserFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
public class ApiUserTests {

    private static Logger logger;


    @BeforeAll
    public static  void initializeUserService(){
        logger = LoggerFactory.getLogger(ApiUserTests.class);
    }



    @Tag("regression")
    @Tag("smoke")
    @DisplayName("GET /users endpoint and structure verification")
    @Test
    public void getAllUsersTest(){

        List<User> actualUsers = UserService.getAllUsers();

        assertNotNull(actualUsers);
        assertFalse(actualUsers.isEmpty());
        actualUsers.
                forEach(user ->
                            assertAll(
                                    () -> assertNotNull(user.getId(),ID_NOT_NULL),
                                    () -> assertNotNull(user.getName(), NAME_NOT_NULL),
                                    () -> assertNotNull(user.getUsername(), USERNAME_NOT_NULL),
                                    () -> assertNotNull(user.getEmail(), EMAIL_NOT_NULL),
                                    () -> assertNotNull(user.getAddress(), ADDRESS_NOT_NULL),
                                    () -> assertNotNull(user.getPhone(), PHONE_NOT_NULL),
                                    () -> assertNotNull(user.getWebsite(), WEBSITE_NOT_NULL),
                                    () -> assertNotNull(user.getCompany(), COMPANY_NOT_NULL)
                            ));
    }

    @Tag("regression")
    @Tag("smoke")
    @ParameterizedTest
    @CsvFileSource(resources = "/positive-data-id.csv")
    @DisplayName("GET /users/{id} and id verification")
    public void getUserByIdTest(int expectedId){
        User user = UserService.getUserById(expectedId);
        assertEquals(expectedId, user.getId());
    }

    @Tag("regression")
    @Tag("smoke")
    @Test
    @DisplayName("POST /users test and created user verification")
    public void createUserTest(){
        User expectedUser = UserFactory.getNewValidUser();
        User actualUser = UserService.createUser(expectedUser);
        assertNotNull(actualUser);
        assertAll(
                () -> assertNotNull(actualUser.getId()),
                () -> assertEquals(expectedUser.getName(), actualUser.getName()),
                () -> assertEquals(expectedUser.getUsername(), actualUser.getUsername()),
                () -> assertEquals(expectedUser.getEmail(), actualUser.getEmail()),
                () -> assertEquals(expectedUser.getAddress(), actualUser.getAddress()),
                () -> assertEquals(expectedUser.getPhone(), actualUser.getPhone()),
                () -> assertEquals(expectedUser.getWebsite(), actualUser.getWebsite()),
                () -> assertEquals(expectedUser.getCompany(), actualUser.getCompany())
        );
    }

    @Tag("regression")
    @Tag("smoke")
    @Test
    @DisplayName("PUT /users/{id} test")
    public void updateUserTest(){
        User userToUpdate = UserFactory.getValidUserToUpdate();
        User updatedUser = UserService.updateUser(userToUpdate);
        assertNotNull(updatedUser);
        assertAll(
                () -> assertEquals(userToUpdate.getId(), updatedUser.getId()),
                () -> assertEquals(userToUpdate.getName(), updatedUser.getName()),
                () -> assertEquals(userToUpdate.getUsername(), updatedUser.getUsername()),
                () -> assertEquals(userToUpdate.getEmail(), updatedUser.getEmail()),
                () -> assertEquals(userToUpdate.getAddress(), updatedUser.getAddress()),
                () -> assertEquals(userToUpdate.getPhone(), updatedUser.getPhone()),
                () -> assertEquals(userToUpdate.getWebsite(), updatedUser.getWebsite()),
                () -> assertEquals(userToUpdate.getCompany(), updatedUser.getCompany())
        );
    }

    @Tag("regression")
    @Tag("smoke")
    @ParameterizedTest
    @ValueSource(ints ={1,2})
    @DisplayName("DELETE /users/{id} test")
    public void deleteUserTest(int id){
        assertTrue(UserService.deleteUser(id));
    }


    @Tag("regression")
    @ParameterizedTest
    @CsvFileSource(resources = "/negative-data-id.csv")
    @DisplayName("Invalid IDs tests shouldn't return any user")
    public void invalidIDsShouldReturnNull(Object id){
        User user = UserService.getUserById(id);
        assertNull(user);
    }

}
