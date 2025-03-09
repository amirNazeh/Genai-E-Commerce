package de.backend.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class TagApiTests {

        @BeforeClass
        public void setup() {
                RestAssured.baseURI = "http://localhost";
                RestAssured.port = 5010;
                RestAssured.basePath = "/ecommerce";
        }

        @Test
        public void testAddTag() throws Exception {
                String requestBody = new String(Files.readAllBytes(Paths.get("src/test/resources/addTagRequest.json")));

                given()
                                .contentType(ContentType.JSON)
                                .body(requestBody)
                                .when()
                                .post("/addtag")
                                .then()
                                .statusCode(200)
                                .body("name", equalTo("NewTag123"))
                                .body("tagId",
                                                matchesPattern("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$"))
                                .body("createdAt", matchesPattern("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d+"))
                                .body("updatedAt", matchesPattern("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2}\\.\\d+"))
                                .log().all();
        }

        @Test
        public void testTagCompleteLifecycle() throws Exception {
                // Create a unique tag name
                String uniqueTagName = "UniqueTag_" + UUID.randomUUID().toString();
                String requestBody = "{\"name\":\"" + uniqueTagName + "\"}";

                // 1. Add Tag Successfully
                String tagId = given()
                                .contentType(ContentType.JSON)
                                .body(requestBody)
                                .when()
                                .post("/addtag")
                                .then()
                                .statusCode(200)
                                .body("name", equalTo(uniqueTagName))
                                .extract().path("tagId").toString();

                // 2. Attempt to Add Duplicate Tag
                given()
                                .contentType(ContentType.JSON)
                                .body(requestBody)
                                .when()
                                .post("/addtag")
                                .then()
                                .statusCode(400);

                // 3. Get All Tags to Validate Presence
                given()
                                .when()
                                .get("/gettags")
                                .then()
                                .statusCode(200)
                                .body("find { it.name == '" + uniqueTagName + "'}.name", equalTo(uniqueTagName));

                // 4. Delete the Tag
                String deleteRequestBody = "{\"tagId\":\"" + tagId + "\"}";
                given()
                                .contentType(ContentType.JSON)
                                .body(deleteRequestBody)
                                .when()
                                .post("/delete/tag")
                                .then()
                                .statusCode(200)
                                .body("ok", equalTo("the Tag is deleted"))
                                .log().all(); // This will log all details of the request and response

                // 5. Attempt to Delete Non-Existent Tag
                given()
                                .pathParam("tagId", tagId)
                                .when()
                                .delete("/delete/tag/{tagId}")
                                .then()
                                .statusCode(404);

        }

}
