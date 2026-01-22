package services;

import objects.User;
import org.hamcrest.Matchers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.List;
import static data.UserServiceData.*;
import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.apache.http.HttpHeaders.CONTENT_TYPE;
import static org.apache.http.HttpStatus.*;
import static utils.TestDataReader.*;

/**
 * Class that implements CRUD methods for the Users
 */

public class UserService {
    private static Logger logger = LoggerFactory.getLogger(UserService.class);
    private static UserService userService;
    private static final String BASE_URL = getTestData("testdata.urls.base-url");

    private UserService() {
    }

    public static UserService getUserService() {
        if (userService == null) {
            return new UserService();
        } else {
            return userService;
        }

    }

    /**
     * Method that returns the user specified by the given id
     * @param id of the user
     * @return the user that was requested
     */
    public static User getUserById(Object id) {
        User user = null;
        try {
            user =
                    given().
                            pathParam("id", id).
                    when().
                            get(BASE_URL + "/{id}", id).
                    then().
                            assertThat().
                            time(Matchers.lessThan(TIME_FOR_SINGLE_REQUEST)).
                            statusCode(SC_OK).
                            header(CONTENT_TYPE, JSON + UTF_8).
                            extract().response().as(User.class);
        } catch (NullPointerException e) {
            logger.error(NULL_POINTER_EXCEPTION_MESSAGE, e);
        } catch (AssertionError e) {
            logger.error(ASSERTION_ERROR_EXCEPTION_MESSAGE + e);
        }
        return user;
    }

    /**
     * Method that returns all the users of the endpoint
     * @return a list of users
     */
    public static List<User> getAllUsers() {
        User[] users = null;
        try {
            users =
                    given().
                    when().
                            get(BASE_URL).
                    then().
                            assertThat().
                            time(Matchers.lessThan(TIME_FOR_MULTIPLE_REQUESTS)).
                            statusCode(SC_OK).
                            header(CONTENT_TYPE, JSON + UTF_8).
                            extract().response().as(User[].class);
        }catch (NullPointerException e) {
            logger.error(NULL_POINTER_EXCEPTION_MESSAGE, e);
        } catch (AssertionError e) {
            logger.error(ASSERTION_ERROR_EXCEPTION_MESSAGE, e);
        }
        return Arrays.asList(users);
    }

    /**
     * Method to create a new user
     * @param user that wants to be created
     * @return the created user
     */
    public static User createUser(User user) {
        User createdUser = null;
        try {
            createdUser =
            given().
                    header(CONTENT_TYPE, JSON).
                    body(user).
            when().
                    post(BASE_URL).
            then().
                    assertThat().
                    time(Matchers.lessThan(TIME_FOR_SINGLE_REQUEST)).
                    statusCode(SC_CREATED).
                    header(CONTENT_TYPE, JSON + UTF_8).
                    extract().response().as(User.class);
        } catch (NullPointerException e) {
            logger.error(NULL_POINTER_EXCEPTION_MESSAGE + e);
        }
        catch (AssertionError e) {
            logger.error(ASSERTION_ERROR_EXCEPTION_MESSAGE + e);
        }

        return createdUser;
    }


    /**
     * Method that edits a user
     * @param user with the given body to be edited
     * @return the edited user
     */
    public static User updateUser(User user) {
        User updatedUser =null;
        try {
             updatedUser =
                    given().
                            header(CONTENT_TYPE, JSON).
                            pathParam("id", user.getId()).
                            body(user).
                    when().
                            put(BASE_URL + "/{id}", user.getId()).
                    then().
                            assertThat().
                            time(Matchers.lessThan(TIME_FOR_SINGLE_REQUEST)).
                            statusCode(SC_OK).
                            header(CONTENT_TYPE,  JSON + UTF_8).
                            extract().as(User.class);
        } catch (NullPointerException e){
            logger.error(NULL_POINTER_EXCEPTION_MESSAGE, e);
        }catch (AssertionError e){
            logger.error(ASSERTION_ERROR_EXCEPTION_MESSAGE, e);
        }
        return updatedUser;
    }


    /**
     * Method that deletes the specified user
     * @param id if the user that wants to be deleted
     * @return true only if the deletion is successful
     */
    public static boolean deleteUser(int id) {
        try {
            given().
                    pathParam("id", id).
            when().
                    delete(BASE_URL + "/{id}", id).
            then().
                    assertThat().
                        time(Matchers.lessThan(TIME_FOR_SINGLE_REQUEST)).
                        statusCode(SC_OK);

            return true;
        } catch (NullPointerException e) {
            logger.error(NULL_POINTER_EXCEPTION_MESSAGE, e);
        } catch (AssertionError e){
            logger.error(ASSERTION_ERROR_EXCEPTION_MESSAGE, e);
        }
        return false;
    }


}
