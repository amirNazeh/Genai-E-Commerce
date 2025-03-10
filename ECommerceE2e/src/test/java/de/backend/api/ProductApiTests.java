package de.backend.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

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
                .statusCode(200)
                .body("size()", greaterThan(0))
                .log().all();
    }

    @Test
    public void testGetProductById() {
        UUID productId = UUID.fromString("01100610-98ea-46a6-b4d9-81f27db5984d");

        given()
                .pathParam("productId", productId)
                .when()
                .get("/getproduct/{productId}")
                .then()
                .statusCode(200)
                .body("productId", equalTo(productId.toString()))
                .log().all();
    }

    @Test
    public void testDeleteProduct() {
        String productJson = "{"
                + "\"productId\": \"01100610-98ea-46a6-b4d9-81f27db5984d\""
                + "}";

        given()
                .contentType(ContentType.JSON)
                .body(productJson)
                .when()
                .post("/delete/product")
                .then()
                .statusCode(200) // Expect 200 OK
                .body("ok", equalTo("the product is deleted")) // Validate the response message
                .log().all();
    }
}
