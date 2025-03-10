package de.backend.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;

public class ProductApiTests {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 5010;
        RestAssured.basePath = "/ecommerce";
    }

    @Test
    public void testGetAllProducts() {
        given()
                .when()
                .get("/getallproducts")
                .then()
                .statusCode(200) // Expect 200 OK
                .body("size()", greaterThan(0)) // Validate that the response contains at least one product
                .log().all();
    }

}
