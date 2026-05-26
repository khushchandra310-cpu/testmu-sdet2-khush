package tests.api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UserAPITest {

    @Test
    public void getPostsTest() {

        Response response = given()

                .when()
                .get("https://jsonplaceholder.typicode.com/posts/1");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test
    public void createPostTest() {

        String requestBody = """
                {
                  "title": "TestMu",
                  "body": "Automation Testing",
                  "userId": 1
                }
                """;

        Response response = given()

                .header("Content-Type", "application/json")

                .body(requestBody)

                .when()
                .post("https://jsonplaceholder.typicode.com/posts");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(response.statusCode(), 201);
    }

    @Test
    public void deletePostTest() {

        Response response = given()

                .when()
                .delete("https://jsonplaceholder.typicode.com/posts/1");

        Assert.assertEquals(response.statusCode(), 200);
    }
}