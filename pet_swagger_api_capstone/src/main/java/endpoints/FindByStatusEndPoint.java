package endpoints;
import static io.restassured.RestAssured.given;
import io.restassured.response.Response;


/**
 * The FindByStatusEndPoint class provides methods to interact with the 'Find Pet by Status' endpoint
 * of the Pet Store API. This class handles the REST API requests and returns the responses to be used
 * for further validations in test cases.
 */

public class FindByStatusEndPoint {
	
    /**
     * Sends a GET request to the 'Find Pet by Status' endpoint with the specified status as a query parameter.
     * Returns the Response object for further processing and validation.
     *
     * @param status The status of the pets to retrieve (e.g., 'available', 'pending', 'sold').
     * @return Response The Response object containing the HTTP response data.
     */
	
    public static Response getFindByStatusOutput(String status) {
    	
        Response response = null;  // Initialize response to null
        
        try {
           
        	// Send the GET request with the base URI and status query parameter
        	
            response = given()
                    .baseUri(Routes.baseURL)  // Set the base URI from Routes class
                    .queryParam("status", status)  // Set the query parameter for pet status
                    .when()
                    .get(Routes.getPetByStatus);  // Send GET request to the endpoint
           
            /*System.out.println("==========================================================");
            System.out.println("FindByStatusResponse:"+response.getBody().asPrettyString());
            System.out.println("==========================================================");*/
          
        } catch (Exception e) {
        	
            // Catch any exceptions that occur during the API request
        	
            System.err.println("An error occurred while retrieving pets by status: " + e.getMessage());
            e.printStackTrace();  // Print stack trace for debugging
        }
        // Return the Response object (could be null if an error occurred)
        return response;
    }
    
    /**
     * Sends a GET request to an invalid URL and returns the Response object.
     *
     * @param invalidUrl The invalid URL to request.
     * @return Response The Response object containing the HTTP response data.
     */
    
    public static Response getResponseForInvalidUrl(String status) {
        Response response = null;  // Initialize response to null
        try {
            
        	String invalidBaseUrl="https://petstore.swagger.io/v2/pet/";
        	// Send the GET request with the invalid URL
            response = given()
                    .baseUri(invalidBaseUrl)  
                    .queryParam("status", status)  // Set the query parameter for pet status
                    .when()
                    .get(Routes.getPetByStatus);  // Send GET request to the endpoint
           
        } catch (Exception e) {
            // Catch any exceptions that occur during the API request
            System.err.println("An error occurred while requesting invalid URL: " + e.getMessage());
            e.printStackTrace();  // Print stack trace for debugging
        }
        // Return the Response object (could be null if an error occurred)
        return response;
    }
    
   
}