package stepdefinitions.DataBaseValidationSteps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.Assert;
import restConnects.DataBaseRestConnector;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import utilities.Utilities;

import java.util.List;
import java.util.Map;

public class databaseSetps {
    DataBaseRestConnector dataBaseRestConnector = new DataBaseRestConnector();
    Response response;


    @When("I query for employees with salary greater than {int}")
    public void iQueryForEmployeesWithSalaryGreaterThan(int salary) {
        String sql="SELECT * FROM employee WHERE salary > "+salary;
        response=dataBaseRestConnector.dbOperation(sql);
        Assert.assertEquals(200,response.getStatusCode());

    }

    @Then("The record for {string} {string} should exist with salary {string}")
    public void theRecordForShouldExistWithSalary(String firstName, String LastName, String Salary) {
        List<Map<String, Object>> actualData=response.jsonPath().getList("");
        boolean matchFound=actualData.stream().anyMatch(record->firstName.equalsIgnoreCase((String) record.get("FIRST_NAME"))&&LastName.equalsIgnoreCase((String) record.get("LAST_NAME"))&&Double.parseDouble(Salary)==Double.parseDouble(record.get("SALARY").toString()));
        Assert.assertTrue(matchFound);

    }


    @Given("User is employed at organization")
    public void userIsEmployedAtOrganization() {
    }
}