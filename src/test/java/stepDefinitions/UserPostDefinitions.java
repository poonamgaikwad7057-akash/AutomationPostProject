package stepDefinitions;

import static org.hamcrest.Matchers. *;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import utils.BaseUser;

public class UserPostDefinitions {

	
	
	@Given("User has POST API URL")
	public void user_has_post_api_url() {
		
		// BaseClass run setup() call
		BaseUser.setup();
	}
	
	@When("User sends POST request")
	public void user_sends_post_request() {
		
		String body = "{ \"name\":\"Poonam\", \"job\":\"QA\"}";
		
		BaseUser.response = BaseUser.request
				
				.header("Content-Type","application/json")
				
				.body(body)
				
				.when()
				
				.post("/api/users");
		
	}
	
	@Then("Verify status code is 201")
	public void verify_status_code_is_201() {
	
		BaseUser.response.then().statusCode(201);
	}
	
	@And("Verify user name")
	public void verify_user_name() {
		BaseUser.response.then().body("name", equalTo("Poonam"));
		
	}
	
	@And("Verify job")
	public void verify_job() {
		
		BaseUser.response.then().body("job", equalTo("QA"));
	}
	
	@And("Print Response")
	public void print_response() {
		
		BaseUser.response.prettyPrint();
	}
}
