package create_find_tests;

import static org.testng.Assert.assertEquals;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.assertTrue;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import payload.PetCategoryDetails;
import endpoints.UserEndPoints;
import utilities.DataProviders;
import utilities.ExtentReportManager;

/**
 * Test class for verifying pet creation through API.
 * Includes validation for status code, content type, response body content, and date header.
 */
@Listeners(ExtentReportManager.class)
public class CreatePetTest {

    /**
     * Test method to verify pet creation API response.
     * Validates the status code, content type, response body, and checks if the "Date" header contains the current date.
     *
     * @param id              The ID of the pet.
     * @param name            The name of the pet.
     * @param status          The status of the pet.
     * @param categoryId      The ID of the pet's category.
     * @param categoryName    The name of the pet's category.
     * @param expectedStatusCode The expected HTTP status code.
     * @param expectedContentType The expected content type of the response.
     * @param expectedString  The string expected to be present in the response body.
     * 
     * Author: Sugirtha C
     */
    @Test(dataProvider = "CreatePets", dataProviderClass = DataProviders.class)
    public void verifyCreatePet(String id, String name, String status, String categoryId,
                                String categoryName, String expectedStatusCode, String expectedContentType, String expectedString) {

        // Create a new PetCategoryDetails object and set its attributes
        PetCategoryDetails newPet = new PetCategoryDetails();
        newPet.setId(id);
        newPet.setName(name);
        newPet.setStatus(status);
        newPet.setCategory(new PetCategoryDetails.Category(categoryId, categoryName));

        Response response;
        try {
            // Send POST request to create a new pet
            response = UserEndPoints.postRequest_2(newPet);
        } catch (Exception e) {
            // Handle exceptions during the API call
            System.err.println("Exception during POST request: " + e.getMessage());
            assertTrue(false, "Failed to get a response from the API: " + e.getMessage());
            return; // Exit the test if the request fails
        }

        // Log the response for debugging purposes
        //System.out.println(response.asPrettyString());
        int actualStatusCode = response.getStatusCode();

        // Validate the status code in the response
        assertEquals(response.getStatusCode(), Integer.parseInt(expectedStatusCode),
                     "Expected Status code is different from the actual code in the response");

        // Validate the content type of the response
        assertTrue(response.getContentType().contains(expectedContentType),
                   "Response type is not as expected. Expected: " + expectedContentType);

        // Validate if the response body contains the expected string
        assertTrue(response.getBody().asString().contains(expectedString),
                   "Response body does not contain the expected string. Expected: " + expectedString);

        // Validate if the "Date" header in the response starts with the current date
        try {
            assertTrue(response.header("Date").startsWith(
                        ZonedDateTime.now(ZoneId.of("GMT")).format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy", Locale.ENGLISH))),
                        "Date header does not start with the current date.");
        } catch (Exception e) {
            // Handle exceptions during date validation
            System.err.println("Exception during date validation: " + e.getMessage());
            assertTrue(false, "Date validation failed: " + e.getMessage());
        }
        
        // Validate response schema only if status code is 200
        if (actualStatusCode == 200) {
            try {
                response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("jsonSchemas/CreatePetSchema.json"));
            } catch (Exception e) {
                System.err.println("Schema validation failed: " + e.getMessage());
                assertTrue(false, "Schema validation failed: " + e.getMessage());
            }
        }
    }
    
    @AfterClass
    public void tearDown() {
    	System.out.println("Tear down as required");
    }
}
