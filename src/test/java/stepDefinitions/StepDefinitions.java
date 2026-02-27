package stepDefinitions;
import io.cucumber.java.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Assert;

import resources.ApiResources;
import resources.TestDataBuilder;
import resources.Utils;

import static io.restassured.RestAssured.given;


public class StepDefinitions extends Utils {

    RequestSpecification reqSp;
    ResponseSpecification respSp;
    Response resp;
   static String placeId;
    TestDataBuilder dataBuilder = new TestDataBuilder();

    @Given("Add Place Payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String lang, String address) {
        System.out.println("Started");
        reqSp=   given().spec(reqspec()).body(dataBuilder.addPlacePayLoad(address, name, lang)).log().all();
    }
    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String api, String method) {
        ApiResources resource = ApiResources.valueOf(api);
        respSp = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
       resp = methodProcessor(reqSp, resource, method);
       System.out.println("Response: " + resp.body().asString());

    }
    @Then("Api call got success with status code {int}")
    public void api_call_got_success_with_status_code(Integer int1) {
        // Write code here that turns the phrase above into concrete actions
        System.out.println(resp.body().asPrettyString());
        Assert.assertEquals(200, resp.getStatusCode());
    }
   @Then("{string} in response body is {string}")
   public void in_response_body_is(String key, String value) {
       Assert.assertEquals(getJsonPathValueByKey(resp, key), value);
   }

    @And("verify place_id created is mapped to {string} using {string}")
    public void verifyPlace_idCreatedIsMapped(String ExpectedName, String endPoint) {
     placeId = getJsonPathValueByKey(resp, "place_id");
        System.out.println("placeId: " + placeId);
    reqSp =  given().spec(reqspec()).queryParam("place_id",placeId);
    user_calls_with_http_request(endPoint, "GET");
    String nameInApi=getJsonPathValueByKey(resp, "name");
    Assert.assertEquals(ExpectedName, nameInApi);
    }


    @Given("DeletePlace Payload")
    public void delete_place_payload() {
        System.out.println("DeletePlace Payload step is being executed! "+ placeId);
        System.out.println("Deleting place with ID: " + placeId);
        reqSp = given().spec(reqspec()).body(dataBuilder.deleteRequestPayload(placeId));
    }


}



