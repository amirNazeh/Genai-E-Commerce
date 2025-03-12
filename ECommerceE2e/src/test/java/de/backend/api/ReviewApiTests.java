package de.backend.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ReviewApiTests {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 5010;
        RestAssured.basePath = "/ecommerce";
    }

    @Test
    public void testAddOrUpdateReview() {
        String reviewDtoJson = """
                    {
                        "rating": 4,
                        "review": "Great product!",
                        "productId": "01100610-98ea-46a6-b4d9-81f27db5984d",
                        "userId": "432f68c1-bd54-499d-87fa-1b468db6af51"
                    }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(reviewDtoJson)
                .when()
                .post("/addreview")
                .then()
                .statusCode(200)
                .body("rating", equalTo(4))
                .body("review", equalTo("Great product!"));
    }
}
