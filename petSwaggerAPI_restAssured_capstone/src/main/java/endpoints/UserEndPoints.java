package endpoints;

import static io.restassured.RestAssured.given;

import java.io.File;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payload.PetCategoryDetails;

public class UserEndPoints {
	
	//getting pet by id
	public static Response getSpecificRequest(String id){
		return given().baseUri(Routes.baseURL).pathParam("id", id).when().get(Routes.getPet+"/{id}");
	}
	
	//getting pet by status
	public static Response getPetByStatusRequest() {
		return given().baseUri(Routes.baseURL).when().get(Routes.getPetByStatus);
	}
	
	//creating a pet
	public static Response postRequest_2(PetCategoryDetails petcategoryDetails) {
		//return given().baseUri(Routes.baseURL).contentType(ContentType.JSON).body(petDetails).when().post(Routes.postPet);
		return given()
				.baseUri(Routes.baseURL)
				.contentType(ContentType.JSON)
				.body(petcategoryDetails)
				.when().post(Routes.postPet);
	}
	
	
	//updating pet details with json file
	public static Response putRequestByFile(File file){
		return given().baseUri(Routes.baseURL).contentType(ContentType.JSON).body(file).when().put(Routes.putPet);
	}
	
	//deleting a pet
	public static Response deleteRequest(String id) {
		return given().baseUri(Routes.baseURL).pathParam("id", id).when().delete(Routes.deletePet+"/{id}");
	}
	

}
