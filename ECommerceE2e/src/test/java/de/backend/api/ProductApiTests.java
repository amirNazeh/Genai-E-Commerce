package de.backend.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import java.io.File;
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
    public void testAddProduct() {
        String productJson = """
                {"name":"hsagd","description":"snmdgsd",
                "weight":54,"dimensions":"76*31*22","sizeType":"One Size","productColors":
                [{"name":"skadg","color":"red","colorId":"","description":"jsgd","isMain":true,"images":[],
                "sizes":[{"size":"One Size","stock":32,"sku":"xfxsddlkje","price":2332,"promotions":[]}],
                "promotions":[]}],"categories":[{"name":"hjgg"}],"tags":[{"name":"sdd"}],
                "shippings":[{"createdAt":"2025-03-09T02:19:06","updatedAt":"2025-03-09T19:09:46",
                "shippingId":"22b199f2-8b88-48b2-beea-63181a2640af","name":"Fast Delivery",
                "governorates":[{"governorateId":"5a832e97-9103-4577-a0fb-9bea4cdecc1d",
                "name":"Alexandria","cost":30,"time":"3-4 days"},
                {"governorateId":"e685883c-f20f-46e9-8915-9b85952f9501","name":"Cairo","cost":50,"time":"2-3 days"}]}]
                ,"selectedSizes":[{"size":"One Size"}]}""";

        File imageFile = new File("C:\\Users\\Ali.ibrahim\\Desktop\\Screenshot 2024-08-18 115735.png");
        given()
                .multiPart("product", productJson, "application/json")
                .multiPart("images", imageFile)
                .when()
                .post("/addproduct2")
                .then()
                .statusCode(200)
                .body("name", equalTo("hsagd"))
                .log().all();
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
                .statusCode(200)
                .body("ok", equalTo("the product is deleted"))
                .log().all();
    }

    @Test
    public void testUpdateProduct() {
        String productJson = """
                                {
                    "createdAt": "2025-03-03T00:45:42.716821",
                    "updatedAt": "2025-03-05T22:32:56.929777",
                    "productId": "403a9222-86bb-45f1-a631-c422fc702ab5",
                    "name": "testtt",
                    "description": "skdhsd",
                    "weight": 76,
                    "dimensions": "76*31*22",
                    "categories": [
                      {
                        "createdAt": "2025-02-24T00:40:54.29032",
                        "updatedAt": "2025-02-24T00:40:54.29032",
                        "categoryId": "49018334-9f66-48ea-9b70-728eed7a8cc6",
                        "name": "hjgg",
                        "imageUrl": "images\\\\category\\\\hjgg\\\\Screenshot 2025-01-30 013745.png"
                      }
                    ],
                    "tags": [
                      {
                        "createdAt": "2025-02-25T19:46:23.509168",
                        "updatedAt": "2025-02-25T19:46:23.509168",
                        "tagId": "ca2e11cc-fa44-4240-9dad-4fb11568a407",
                        "name": "as"
                      }
                    ],
                    "productColors": [
                      {
                        "name": "sdjh",
                        "color": "red",
                        "colorId": "e20eda18-10c2-4b51-a832-122d2d4d3102",
                        "description": "jshd",
                        "isMain": true,
                        "images": [
                          {
                            "createdAt": "2025-03-03T00:45:42.919704",
                            "updatedAt": "2025-03-03T00:45:42.919704",
                            "imageId": "c6fe4052-91c6-407c-8d34-a3d234d55f38",
                            "fileName": "0_WhatsApp Image 2025-02-18 at 1.34.14 AM (1).jpeg",
                            "imageUrl": "images/403a9222-86bb-45f1-a631-c422fc702ab5/red/0_WhatsApp Image 2025-02-18 at 1.34.14 AM (1).jpeg"
                          }
                        ],
                        "sizes": [
                          {
                            "size": "One Size",
                            "stock": 65,
                            "sku": "hagda",
                            "price": 65,
                            "sizeId": "fffca184-de64-4d12-bd22-395f642d1985",
                            "promotions": []
                          }
                        ],
                        "promotions": []
                      }
                    ],
                    "averageRating": 0,
                    "reviews": [],
                    "shippings": [
                      {
                        "createdAt": "2025-03-09T02:19:06",
                        "updatedAt": "2025-03-09T19:09:46",
                        "shippingId": "22b199f2-8b88-48b2-beea-63181a2640af",
                        "name": "Fast Delivery",
                        "governorates": [
                          {
                            "governorateId": "5a832e97-9103-4577-a0fb-9bea4cdecc1d",
                            "name": "Alexandria",
                            "cost": 30,
                            "time": "3-4 days"
                          },
                          {
                            "governorateId": "e685883c-f20f-46e9-8915-9b85952f9501",
                            "name": "Cairo",
                            "cost": 50,
                            "time": "2-3 days"
                          }
                        ]
                      }
                    ],
                    "selectedSizes": [
                      {
                        "selectedSizeId": "80dbf9d8-4236-4514-b125-5648043cb109",
                        "size": "One Size"
                      }
                    ],
                    "sizeType": "One Size"}
                """;
        given()
                .contentType(ContentType.JSON)
                .body(productJson)
                .when()
                .post("/updateproduct")
                .then().log().all()
                .statusCode(200).log()
                .all()
                .body("name", equalTo("testtt"))
                .log().all();
    }

}
