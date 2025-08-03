package stepdefinitions.CommonSteps;

import restConnects.APIBaseRestConnector;
import restConnects.DataBaseRestConnector;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.junit.Assert;
import utilities.Utilities;

public class commonSteps {
    DataBaseRestConnector dataBaseRestConnector = new DataBaseRestConnector();
    APIBaseRestConnector apiBaseRestConnector = new APIBaseRestConnector();

    Response response;

    @Given("I request user details for id {int}")
    public void i_request_user_details_for_id(Integer id) {
        response = apiBaseRestConnector.getProductsById(id);

//        System.out.println(response.jsonPath().getString("description")); // extract value
//        System.out.println(response.jsonPath().getString("reviews.comment")); // extract value

//        System.out.println(response.getHeader("Content-Type")); // get header
        System.out.println(response.getTime()); // response time in ms
    }

    @Given("I create a user with name {string} and job {string}")
    public void i_create_user(String name, String job) {

    }

    @Then("I should get response code {int}")
    public void i_should_get_response_code(Integer expectedCode) {
    }

    @Then("User email should contain {string}")
    public void user_email_should_contain(String keyword) {
        String email = response.jsonPath().getString("data.email");
    }

    @Then("Created user should have id and createdAt field")
    public void created_user_fields() {

    }

    @Given("clean initial state")
    public void cleanInitialState() {
        String sql = Utilities.loadQuery("delete.sql");
        response=dataBaseRestConnector.dbOperation(sql);
        Assert.assertEquals(200,response.getStatusCode());


    }

    @And("Load test data in {string} table")
    public void loadTestDataInTable(String tableName) {
        String sql = Utilities.loadQuery(tableName+".sql");
        response=dataBaseRestConnector.dbOperation(sql);
        Assert.assertEquals(200,response.getStatusCode());

    }

    @And("Wait for {int} seconds")
    public void waitForSeconds(int seconds) throws InterruptedException {
        Thread.sleep(seconds* 1000L);
    }


}
