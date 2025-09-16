package create_find_tests;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import endpoints.FindByStatusEndPoint;
import io.restassured.response.Response;
import utilities.DataProviders;
import utilities.ExtentReportManager;

/**
 * The FindByStatusTests class contains test cases for validating the 'Find Pet by Status' endpoint
 * of the Pet Store API. This class tests various scenarios based on different status combinations
 * provided in the data provider. The validations include:
 *
 * 1. Ensuring that invalid statuses or mixed statuses result in an empty array response.
 * 2. Verifying that the response body contains only the expected status strings.
 * 3. Checking that no unexpected status strings are present in the response body.
 * 4. Validating that the HTTP status code matches the expected value.
 *
 * Author: Sugirtha C
 */

@Listeners(ExtentReportManager.class)
public class FindByStatusTests {
	
    /**
     * Validates the response from the 'Find Pet by Status' endpoint based on various status combinations.
     * It checks if the response body and status code match the expected values provided in the data provider.
     *
     * @param status            The status or combination of statuses to query (e.g., 'available', 'sold').
     * @param expectedStatusCode The expected HTTP status code from the response.
     * @param expectedString1    The first expected status string in the response body.
     * @param expectedString2    The second expected status string in the response body (can be null).
     */
	
    @Test(dataProvider = "PetsByStatus", dataProviderClass = DataProviders.class)
    
    public void validatePetsByStatus(String status, String expectedStatusCode, String expectedString1, String expectedString2) {
        // Call the endpoint method to get the Response object
        Response response = FindByStatusEndPoint.getFindByStatusOutput(status);
        // Extract the response body as a String
        String responseBody = response.getBody().asString();
        // List of all possible valid statuses
        List<String> validStatuses = Arrays.asList("available", "pending", "sold");
        // Split the status string by comma into an array
        String[] statuses = status.split(",");
        // Flag to check if all statuses are valid
        boolean containsOnlyValidStatuses = true;
        // Check if each status is valid
        for (String s : statuses) {
            if (!validStatuses.contains(s.trim())) {
                containsOnlyValidStatuses = false;
                break;
            }
        }
        // If any status is invalid, the response body should be an empty array
        if (!containsOnlyValidStatuses) {
            assertTrue(responseBody.equals("[]"), "Response body is not an empty array for invalid or mixed status.");
        } else {
            // Validate that the response contains the first expected status string
            assertTrue(responseBody.contains(expectedString1), "Response body does not contain expected string1");
            // Check if the second expected string is not null or empty, then validate
            if (expectedString2 != null && !expectedString2.isEmpty()) {
                assertTrue(responseBody.contains(expectedString2), "Response body does not contain expected string2");
            }
            // Check for the absence of any unexpected statuses in the response
            for (String statusToExclude : validStatuses) {
                if (!statusToExclude.equals(expectedString1) &&
                    (expectedString2 == null || !statusToExclude.equals(expectedString2))) {
                    assertFalse(responseBody.contains(statusToExclude), "Response body contains unexpected status message of pets: " + statusToExclude);
                }
            }
        }
        // Additional assertion to validate that the HTTP status code matches the expected value
        assertEquals(response.getStatusCode(), Integer.parseInt(expectedStatusCode), "Status code does not match");
    }
    
    
    public class FindByStatusInvalidUrlTests {
        /**
         * Tests the response from an invalid URL to ensure that the API returns a 404 status code
         * and a message indicating "404 Not Found".
         */
        @Test
        public void validateInvalidUrlResponse() {
            // Define the status query parameter value
            String status = "available";  // This can be any valid status as a query parameter
            // Call the endpoint method to get the Response object for the invalid URL
            Response response = FindByStatusEndPoint.getResponseForInvalidUrl(status);
            // Extract the status code and response body
            int statusCode = response.getStatusCode();
            String responseBody = response.getBody().asString();
            // Assert that the status code is 404
            assertEquals(statusCode, 404, "Status code does not match expected 404 for invalid URL.");
            // Assert that the response body contains the "404 Not Found" message
            assertTrue(responseBody.contains("null for uri"), "Response body does not contain the expected error.");
        }
    }
    
   
    
    @AfterClass
    public void tearDown() {
    	System.out.println("Tear down as required");
    }
}