package restConnects;

import base.BaseTest;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class APIBaseRestConnector extends BaseTest {

    public Response getUser(int id) {
        return given().log().all()
                .spec(apiRequestSpec)
                .when()
                .get("/products/" + id)
                .then().log().all()
                .spec(apiResponseSpec)
                .extract()
                .response();
    }

    public Response getProductsById(int id) {
        return given().log().all()
                .spec(apiRequestSpec)
                .when()
                .get("/products/" + id)
                .then().log().all()
                .spec(apiResponseSpec)
                .extract()
                .response();
    }

    public Response getAllProducts() {
        return given().log().all()
                .spec(apiRequestSpec)
                .when()
                .get("/products")
                .then().log().all()
                .spec(apiResponseSpec)
                .extract()
                .response();
    }

    public int getStatusCode(String thumbnailUrl) {
        return given().log().all()
                .baseUri(thumbnailUrl)
                .when()
                .get("")
                .then().log().all()
                .spec(apiResponseSpec)
                .extract()
                .response()
                .getStatusCode();
    }

}
