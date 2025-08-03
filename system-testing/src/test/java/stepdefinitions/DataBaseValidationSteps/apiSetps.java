package stepdefinitions.DataBaseValidationSteps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;
import restConnects.APIBaseRestConnector;
import restConnects.DataBaseRestConnector;

import java.util.List;
import java.util.Map;

public class apiSetps {
    APIBaseRestConnector apiBaseRestConnector =new APIBaseRestConnector();
    Response response;
    List<String> thumbnails;

    @Given("I request product details for all products")
    public void iRequestProductDetailsForAllProducts() {
        response=apiBaseRestConnector.getAllProducts();
        thumbnails=response.jsonPath().getList("products.collect {it.thumbnail}");
    }

    @When("Product {int} details are received")
    public void productDetailsAreReceived(int numberOfProducts) {
        Assert.assertEquals(thumbnails.size(),numberOfProducts);

    }

    @Then("Validate all thumbnail link are working")
    public void validateAllThumbnailLinkAreWorking() {
        for(String thumbnail: thumbnails){
            Assert.assertEquals(apiBaseRestConnector.getStatusCode(thumbnail),200);
        }
    }
}