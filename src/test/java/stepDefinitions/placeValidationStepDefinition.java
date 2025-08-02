package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import org.junit.Assert;
import resources.APIResources;
import resources.SharedContext;
import resources.TestDataBuild;
import resources.Utils;
import utils.AddPlaceAPI;
import utils.AddPlaceAPIResponse;
import utils.ReuseableCustomMethods;

import static io.restassured.RestAssured.given;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class placeValidationStepDefinition extends Utils {
	AddPlaceAPI addPlaceAPIObj;
	Response response;
//	List<RequestSpecification> delReq = new ArrayList<RequestSpecification>();
	List<Response> delResponse = new ArrayList<Response>();
	RequestSpecification reqSpec;
	ReuseableCustomMethods rsCustom = new ReuseableCustomMethods();
	static AddPlaceAPIResponse addPlaceResonse;
	SharedContext sharedContexObject = null;

	@Given("addPlaceAPI payload with {string}, {string} and {string}")
	public void add_place_api_payload_with_and(String houseName, String address, String language){ 
		addPlaceAPIObj= TestDataBuild.addPlaceAPIPayload(houseName, address, language);
		
		
	    
	}
	@When("user send {string} request using {string} http method")
	public void user_send_request_using_http_method(String resource, String httpMethod) throws IOException {
		APIResources resourceAPI = APIResources.valueOf(resource);
		reqSpec = given().spec(requestSpecification());
//		boolean checkgetPlace = sharedContexObj.getPlaceId().isEmpty();
		sharedContexObject = SharedContext.getInstance();
		boolean checkgetPlace = sharedContexObject.getPlaceId().isEmpty();
		if(httpMethod.equalsIgnoreCase("post"))
		{
			if(resource.equals("addPlaceAPI"))
			{
				reqSpec =reqSpec.body(addPlaceAPIObj);
			}
			
			response =reqSpec.when().post(resourceAPI.getResource());
		}
		else if(httpMethod.equalsIgnoreCase("get"))
		{
			
			response = reqSpec.queryParam("place_id", rsCustom.getClassVariablesByKey(addPlaceResonse, "place_id")).when().get(resourceAPI.getResource());
		}
		else if(httpMethod.equalsIgnoreCase("delete"))
		{
			if(!sharedContexObject.getPlaceId().isEmpty())
			{
				for(String placeID:sharedContexObject.getPlaceId())
				{
					delResponse.add(reqSpec.body(TestDataBuild.deletePlaceAPI(placeID)).when().delete(resourceAPI.getResource()));
//					sharedContexObject.removePlaceID(placeID);;
				}
			}
			
			
			{
//				String placeId = sharedContexObject.getPlaceId().get(0);
////				String bodyJson = "{\r\n"
////						+ "    \"place_id\":\""+placeId+"\"\r\n"
////						+ "}";
////				String responseString = given().baseUri("https://rahulshettyacademy.com").queryParam("key", "qaclick123").body(bodyJson).when().delete("/maps/api/place/delete/json")
////				.then().extract().response().asString();
//				reqSpec =reqSpec.body(TestDataBuild.deletePlaceAPI(placeId));
//				sharedContexObject.removePlaceID(placeId);
				
			}
			
//			reqSpec =reqSpec.body(TestDataBuild.deletePlaceAPI(rsCustom.getClassVariablesByKey(addPlaceResonse, "place_id")));
//			String responseString = reqSpec.when().delete(resourceAPI.getResource()).then().extract().response().asString();
//			ValidatableResponse valResponse=response.then().spec(responseSpecification(200));
//			String delResponse = valResponse.extract().response().asString();
//			System.out.println("Checking");
			
		}
	    
	}
	@Then("{string} response code should be {int}")
	public void response_code_should_be(String resourceAPI, int expectedResponseCode) {
		if(resourceAPI.equals("deletePlaceAPI"))
		{
			if(!delResponse.isEmpty())
			{
				for(Response resDel:delResponse)
				{
					resDel.then().spec(responseSpecification(expectedResponseCode));
					
				}
			}
		}
		else if(resourceAPI.equals("addPlaceAPI"))
		{
			response.then().spec(responseSpecification(expectedResponseCode));
		}
		
		
		
//		String delResponse = valResponse.extract().response().asString();
	}
	
	@Then("{string} response {string} should be {string}")
	public void response_should_be(String apiResource, String key, String value) {
		if(apiResource.equals("addPlaceAPI"))
		{
			addPlaceResonse = response.then().extract().as(AddPlaceAPIResponse.class);
			String placeID = rsCustom.getClassVariablesByKey(addPlaceResonse, "place_id");
			if(!sharedContexObject.getPlaceId().contains(placeID))
			{
				sharedContexObject.setPlaceId(placeID);
			}
			
			String actualValue = rsCustom.getClassVariablesByKey(addPlaceResonse, key);
			Assert.assertEquals(value,actualValue);
			//Assert.assertEquals();
		}
		else if(apiResource.equals("deletePlaceAPI"))
		{
			if(!delResponse.isEmpty())
			{
				for(Response delRes:delResponse)
				{
					String delResponse = delRes.then().extract().response().asString();
					String actualValue = rsCustom.jsonPath(delResponse, key);
					Assert.assertEquals(value,actualValue);
				}
			}
			
			
		}
		
		
	    
	}
	@Then("{string} should match with {string} request")
	public void should_match_with_request(String reqParam, String resource) throws IOException {
		if(resource.equals("getPlaceAPI"))
		{
			user_send_request_using_http_method(resource, "get");
		}
		
		String reqParamValue = rsCustom.getClassVariablesByKey(addPlaceAPIObj, reqParam);
		String actualName = rsCustom.jsonPath(response.asString(), "name");
		Assert.assertEquals(reqParamValue, actualName);
	}
	



}
