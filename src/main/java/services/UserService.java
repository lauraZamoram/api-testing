package services;

import io.restassured.response.Response;
import lombok.Data;
import lombok.NoArgsConstructor;
import objects.User;
import static io.restassured.RestAssured.given;
import static data.UserServiceData.*;

/**
 * Class that implements CRUD methods for the Users
 */
@Data
@NoArgsConstructor
public class UserService {
    private Response response;
    private int statusCode;
    private String header;
    private int usersLength;
    private User[] users;

    /**
     * Performs the GET method and filters by id
     * @param id of the user that wants to get
     * @return current UserService instance
     */
    public UserService getUserById(int id){
        response =
                given().
                        queryParam(ID, id).
                when().
                        get(ENDPOINT).
                then().
                        extract().response();
        saveMetadata(response);
        return this;
    }

    /**
     * Performs GET method returning all the users in the endpoint
     * @return  current UserService instance
     */
    public UserService getUsers(){
        response=
                given().
                when().
                        get(ENDPOINT).
                then().
                        extract().response();
        saveMetadata(response);
        return this;
    }

    /**
     * Performs the POST method
     * @param user that wants to be created
     * @return current UserService instance
     */
    public UserService createUser(User user){
        response =
                given().
                        header(CONTENT_TYPE, APPLICATION_JSON).
                        body(user).
                when().
                        post(ENDPOINT).
                then().
                        extract().response();
        saveMetadata(response);
        return this;
    }

    /**
     * Performs the PUT method
     * @param user the data that replaces the old user data
     * @return current UserService instance
     */
    public UserService updateUser (User user){
        response =
                given().
                        header(CONTENT_TYPE, APPLICATION_JSON).
                        pathParam(ID, user.getId()).
                        body(user).
                when().
                        put(ENDPOINT_WITH_ID, user.getId()).
                then().
                        extract().response();
        saveMetadata(response);
        return this;
    }

    /**
     * Performs the DELETE method
     * @param id of the user that wants to be deleted
     * @return current UserService instance
     */
    public UserService deleteUser (int id){
        response =
                given().
                        pathParam(ID, id).
                when().
                        delete(ENDPOINT_WITH_ID, id).
                then().
                        extract().response();
        saveMetadata(response);
        return this;
    }

    /**
     * Method that receives the response and saves header, body, statuscode, and num of users in the body
     * @param response
     */
    private void saveMetadata(Response response){
        statusCode =  response.getStatusCode();
        header = response.getHeader(CONTENT_TYPE);
        users = response.as(User[].class);
        usersLength = users.length;
    }

}
