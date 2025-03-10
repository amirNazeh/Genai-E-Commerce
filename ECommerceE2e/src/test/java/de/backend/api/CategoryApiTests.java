package de.backend.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.delete;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.UUID;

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

    @Test(priority = 2)
    public void testDeleteCategory() {
        UUID categoryId = UUID.fromString("49018334-9f66-48ea-9b70-728eed7a8cc6");

        String requestBody = "{ \"categoryId\": \"" + categoryId + "\" }";
        given()
                .contentType(ContentType.JSON).body(requestBody)
                .when().post("/delete/category").then()
                .statusCode(200)
                .body("ok", equalTo("the Category is deleted")).log().all();

    }

    @Test(priority = 4)
    public void testDeleteCategoryDeletionException() {
        UUID categoryId = UUID.fromString("49018334-9f66-48ea-9b70-728eed7a8cc6");

        String requestBody = "{ \"categoryId\": \"" + categoryId + "\" }";
        // check category exception if category is associated with product
        given()
                .contentType(ContentType.JSON).body(requestBody)
                .when().post("/delete/category").then()
                .statusCode(400)
                .body("message", equalTo("Cannot delete category. It is associated with existing products."))
                .log().all();
    }

    @Test(priority = 3)
    public void testAddCategory() {
        String createCategoryRequestBody = "{  \"name\": \"Test4 Category\" }";
        given()
                .contentType(ContentType.JSON).body(createCategoryRequestBody)
                .when().post("/addcategory")
                .then()
                .statusCode(200);
        // check duplication
        given()
                .contentType(ContentType.JSON).body(createCategoryRequestBody)
                .when().post("/addcategory")
                .then()
                .statusCode(400);
    }
}
