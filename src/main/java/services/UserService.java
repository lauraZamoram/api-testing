package services;

import io.restassured.response.Response;
import lombok.Data;
import lombok.NoArgsConstructor;
import objects.User;
import objects.Users;
import utils.factories.UserFactory;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.head;

@Data
@NoArgsConstructor
public class UserService {
    private final String endpoint = "https://jsonplaceholder.typicode.com/users";
    private Response response;
    private int statusCode;
    private String header;
    private int usersLength;

    public User[] getUserById(int id){
        User[] users;
        response =
                given().
                        queryParam("id", id).
                when().
                        get(endpoint).
                then().
                        log().body().
                        extract().response();
        statusCode =  response.getStatusCode();
        header = response.getHeader("Content-Type");
        users = response.as(User[].class);
        return users;
    }

    public User[] getUsers(){
        User[] users;
        response=
                given().
                when().
                        get(endpoint).
                then().
                        log().body().
                        extract().response();
        statusCode = response.getStatusCode();
        header = response.getHeader("Content-Type");
        users = response.as(User[].class);
        usersLength = users.length;
        return users;
    }


}
