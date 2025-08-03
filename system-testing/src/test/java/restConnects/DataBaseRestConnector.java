package restConnects;

import base.BaseTest;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class DataBaseRestConnector extends BaseTest {


    public Response getAllEmployee() {
        return given().log().all()
                .spec(dbRequestSpec)
                .when()
                .get("")
                .then().log().all()
                .spec(dbResponseSpec)
                .extract()
                .response();
    }


    public Response dbOperation(String query){
        return given().log().all()
                .spec(dbRequestSpec)
                .body(query)
                .when()
                .post("/runquery")
                .then().log().all()
                .spec(dbResponseSpec)
                .extract()
                .response();
    }
}
