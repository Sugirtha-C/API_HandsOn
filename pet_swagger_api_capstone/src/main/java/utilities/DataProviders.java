package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	// DataProvider method to supply data for creating an employee.
	// It reads data from an Excel file located in the specified path and sheet.

	@DataProvider(name="PetsByStatus")
	public static Object[][] getPetByStatus() throws IOException{
	String filepath=System.getProperty("user.dir") + "/src/test/resources/testdata/petsByStatus.xlsx";
	String sheetName="Sheet2";
	return ExcelUtilities.getDataArray(filepath, sheetName);
}

	@DataProvider(name="CreatePets")
	public static Object[][] createPets() throws IOException{
	String filepath=System.getProperty("user.dir") + "/src/test/resources/testdata/CreatePets.xlsx";
	String sheetName="Sheet3";
	return ExcelUtilities.getDataArray(filepath, sheetName);

}
	
}
