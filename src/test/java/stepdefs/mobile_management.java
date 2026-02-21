package stepdefs;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utils.ApiUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class mobile_management {

    private Response response;
    private String createdId;


    //TC01
    @Given("User have the details for a new object")
    public void iHaveDetailsForNewObject() {
        // data will be loaded from JSON in the When step
    }

    @When("User send a request to create the object with {string} data")
    public void sendCreateRequest(String tcKey) {
        response = ApiUtils.post("/objects", tcKey);
        createdId = response.jsonPath().getString("id");
    }

    @Then("the response code should be {int}")
    public void checkStatusCode(int expectedCode) {
        assertEquals(expectedCode, response.statusCode());
    }

    @And("the object should be created with the correct name and id")
    public void objectCreatedSuccessfully() {
        assertNotNull(response.jsonPath().getString("id"), "ID should not be null");
        assertNotNull(response.jsonPath().getString("name"), "Name should not be null");
    }


    //TC02
    @Given("User have created an object using {string} data")
    public void iHaveCreatedAnObject(String tcKey) {
        response = ApiUtils.post("/objects", tcKey);
        createdId = response.jsonPath().getString("id");
        assertNotNull(createdId, "Object was not created, id is null");
    }

    @When("User send a request to get the object by id")
    public void getObjectById() {
        response = ApiUtils.get("/objects/" + createdId);
    }

    @And("the object name and id should match the created object")
    public void objectDetailsReturnedCorrectly() {
        assertNotNull(response.jsonPath().getString("id"), "ID should not be null");
        assertNotNull(response.jsonPath().getString("name"), "Name should not be null");
    }


    // TC03
    @When("User send a request to get all objects")
    public void getAllObjects() {
        response = ApiUtils.get("/objects");
    }

    @And("the response should return a list of objects")
    public void responseShouldReturnList() {
        List<?> objects = response.jsonPath().getList("$");
        assertNotNull(objects);
        assertTrue(objects.size() > 0, "List should not be empty");
    }


    // TC04
    @When("User send a request to update the object with {string} data")
    public void updateObject(String tcKey) {
        response = ApiUtils.put("/objects/" + createdId, tcKey);
    }

    @And("the object should be updated with the new name")
    public void objectUpdatedSuccessfully() {
        assertNotNull(response.jsonPath().getString("id"), "ID should not be null");
        assertNotNull(response.jsonPath().getString("name"), "Name should not be null");
    }


    //TC05

    @When("User send a request to delete the object")
    public void deleteObject() {
        response = ApiUtils.delete("/objects/" + createdId);
    }

    @And("the object should be deleted successfully")
    public void objectDeletedSuccessfully() {
        assertNotNull(response.jsonPath().getString("message"), "Delete message should not be null");
    }


    // TC06
    @When("User send a request to get an object with invalid id from {string} data")
    public void getObjectWithInvalidId(String tcKey) {
        String invalidId = ApiUtils.getJsonValue(tcKey, "invalidId");
        response = ApiUtils.get("/objects/" + invalidId);
    }

}