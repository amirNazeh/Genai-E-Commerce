package de.backend.api;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.UUID;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class ShippingApiTests {
    @BeforeClass
    public void setup() {
        // Set the base URI and port for the API
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 5010; // Replace with your server port
        RestAssured.basePath = "/ecommerce";
    }

    @Test
    public void TestShippingLifeCycle() {
        String name = "TestShipping_" + UUID.randomUUID().toString();
        String shipId = UUID.randomUUID().toString();

        String shippingJson = """
                    {
                        "name": "%s",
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
                """.formatted(name);

        // add shipping
        String shippingId = given()
                .contentType(ContentType.JSON)
                .body(shippingJson)
                .when()
                .post("/addshipping")
                .then().log().all()
                .statusCode(200)
                .body("shippingId", notNullValue()).log().all()
                .extract().path("shippingId").toString();

        // check Duplicated
        given()
                .contentType(ContentType.JSON)
                .body(shippingJson)
                .when()
                .post("/addshipping")
                .then().log().all()
                .statusCode(400);
        // get one shipping
        given()
                .pathParam("shippingId", shippingId)
                .when()
                .get("/getshipping/{shippingId}")
                .then()
                .statusCode(200)
                .body("name", equalTo(name));
        // check if not found shipping
        given()
                .pathParam("shippingId", shipId)
                .when()
                .get("/getshipping/{shippingId}")
                .then()
                .statusCode(404);
        // update shipping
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
        // check if the shipping id is sent
        String checkUpdatedShippingJson = """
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
                .body(checkUpdatedShippingJson)
                .when()
                .post("/updateshipping")
                .then()
                .statusCode(400);
        // check if shipping not found in update endpoint
        String checkNotFoundUpdatedShippingJson = """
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
                """.formatted(shipId);
        given()
                .contentType(ContentType.JSON)
                .body(checkNotFoundUpdatedShippingJson)
                .when()
                .post("/updateshipping")
                .then()
                .statusCode(404);
        // delete shipping
        String deleteShippingJson = """
                {
                "shippingId": "%s"
                }
                """.formatted(shippingId);
        // delete shipping
        given()
                .contentType(ContentType.JSON)
                .body(deleteShippingJson)
                .when()
                .post("/deleteshipping")
                .then()
                .statusCode(200)
                .body("ok", equalTo("the Shipping is deleted"))
                .log().all();
        // check not found exception delete
        given()
                .contentType(ContentType.JSON)
                .body(deleteShippingJson)
                .when()
                .post("/deleteshipping")
                .then()
                .statusCode(404);
    }

}
