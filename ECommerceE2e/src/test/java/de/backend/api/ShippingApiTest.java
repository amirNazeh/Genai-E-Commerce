package de.backend.api;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.UUID;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ShippingApiTest {
    @BeforeClass
    public void setup() {
        // Set the base URI and port for the API
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 5010; // Replace with your server port
        RestAssured.basePath = "/ecommerce";
    }

    @Test
    public void testAddShipping() {
        String shippingJson = """
                    {
                        "name": "Fast Delivery",
                        "governorates": [
                            {
                                "name": "Cairo",
                                "cost": 50.00,
                                "time": "2-3 days"
                            },
                            {
                                "name": "Alexandria",
                                "cost": 30.00,
                                "time": "3-4 days"
                            }
                        ]
                    }
                """;
        given()
                .contentType(ContentType.JSON)
                .body(shippingJson)
                .when()
                .post("/addshipping")
                .then()
                .statusCode(200)
                .body("ok", equalTo("the shipping created"));
    }

    @Test
    public void testGetShippings() {
        given()
                .when()
                .get("/getshipping")
                .then()
                .statusCode(200)
                .body("$", hasSize(greaterThan(0)));
    }

    @Test
    public void testGetOneShipping() {
        UUID shippingId = UUID.fromString("02d82d84-1ea1-4196-aa3f-84afaaaf7e14");
        given()
                .pathParam("shippingId", shippingId)
                .when()
                .get("/getshipping/{shippingId}")
                .then()
                .statusCode(200)
                .body("shippingId", equalTo(shippingId.toString()));
    }

    // @Test
    // public void testDeleteShipping_Success() {

    // String name = "TestShipping_" + UUID.randomUUID().toString();

    // String createShippingJson = """
    // {
    // "name": "%s",
    // "governorates": [
    // {
    // "name": "Cairo",
    // "cost": 50.00,
    // "time": "2-3 days"
    // },
    // {
    // "name": "Alexandria",
    // "cost": 30.00,
    // "time": "3-4 days"
    // }
    // ]
    // }
    // """.formatted(name);

    // String shippingId = given()
    // .contentType(ContentType.JSON)
    // .body(createShippingJson)
    // .when()
    // .post("/addshipping")
    // .then()
    // .statusCode(200)
    // .body("shippingId", notNullValue())
    // .extract().path("shippingId").toString();

    // String deleteShippingJson = """
    // {
    // "shippingId": "%s"
    // }
    // """.formatted(shippingId);

    // given()
    // .contentType(ContentType.JSON)
    // .body(deleteShippingJson)
    // .when()
    // .post("/deleteshipping")
    // .then()
    // .statusCode(200)
    // .body("ok", equalTo("the Shipping is deleted"))
    // .log().all();

    // given()
    // .contentType(ContentType.JSON)
    // .body(deleteShippingJson)
    // .when()
    // .post("/deleteshipping")
    // .then()
    // .statusCode(404);
    // }

    @Test
    public void testDeleteShipping_NotFound() {
        UUID shippingId = UUID.fromString("d809442a-97e6-47c5-bf8e-14ad6fc4a6fb");
        // if not found
        String shippingJson = """
                    {
                        "shippingId": "%s"
                    }
                """.formatted(shippingId);
        given()
                .contentType(ContentType.JSON)
                .body(shippingJson)
                .when()
                .post("/deleteshipping")
                .then()
                .statusCode(404)
                .body("message", equalTo("Shipping with ID " + shippingId + " not found."));
    }

    @Test
    public void testUpdateShipping() {
        UUID shippingId = UUID.fromString("22b199f2-8b88-48b2-beea-63181a2640af");

        String updatedShippingJson = """
                    {
                        "shippingId": "%s",
                        "name": "Fast Delivery",
                        "governorates": [
                            {
                                "name": "Cairo",
                                "cost": 50.00,
                                "time": "2-3 days"
                            },
                            {
                                "name": "Alexandria",
                                "cost": 30.00,
                                "time": "3-4 days"
                            }
                        ]
                    }
                """.formatted(shippingId);

        given()
                .contentType(ContentType.JSON)
                .body(updatedShippingJson)
                .when()
                .post("/updateshipping")
                .then()
                .statusCode(200)
                .body("name", equalTo("Fast Delivery"))
                .body("shippingId", equalTo(shippingId.toString()));
    }
}
