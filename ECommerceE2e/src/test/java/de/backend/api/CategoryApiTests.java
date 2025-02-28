package de.backend.api;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CategoryApiTests {
    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 5010;
        RestAssured.basePath = "/ecommerce";
    }

    @AfterClass
    public void tearDown() {
        RestAssured.reset();
    }

    @Test(priority = 1)
    public void testGetCategories() {
        System.out.println("Testing GET /getCategories");
        given()
            .accept("application/json")
        .when()
            .get("/getCategories")
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0))
            .log().all();
    }
}
