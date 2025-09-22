
# PetSwagger API Project

This project is designed to automate the API testing for the Pet Store API using Java. It includes endpoints for finding pets by their status and creating new pets. The project is structured to support test automation using data-driven and utility-based approaches.

## Project Structure

The project follows a Maven directory structure as outlined below:

```
PetSwaggerAPI/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── endpoints/
│   │   │   │   ├── FindByStatusEndPoint.java
│   │   │   │   ├── Routes.java
│   │   │   │   └── UserEndPoints.java
│   │   │   │
│   │   │   ├── payload/
│   │   │   │   └── PetCategoryDetails.java
│   │   │   │
│   │   │   └── utilities/
│   │   │       ├── DataProviders.java
│   │   │       ├── ExcelUtilities.java
│   │   │       └── ExtentReportManager.java
│   │
│   ├── test/
│   │   ├── java/
│   │   │   └── create_find_tests/
│   │   │       ├── CreatePetTest.java
│   │   │       └── FindByStatusTests.java
│   │
│   └── resources/
│       ├── testdata/
│       └── TestReport/
│
└── pom.xml
```

### Key Components

- **Endpoints**: Contains classes for defining API endpoints and routes.
  - `FindByStatusEndPoint.java`: Handles API requests for finding pets by status.
  - `Routes.java`: Defines API routes.
  - `UserEndPoints.java`: General user endpoint functionalities.
  
- **Payload**: Defines the structure of API request bodies.
  - `PetCategoryDetails.java`: Models the data for pet categories.

- **Utilities**: Contains utility classes for data management and reporting.
  - `DataProviders.java`: Provides data for data-driven tests.
  - `ExcelUtilities.java`: Manages Excel file interactions for data-driven testing.
  - `ExtentReportManager.java`: Handles test reporting using Extent Reports.

- **Tests**: Contains test classes for the endpoints.
  - `CreatePetTest.java`: Tests for creating a new pet.
  - `FindByStatusTests.java`: Tests for finding pets by their status.

- **Resources**: Stores test data and reports.
  - `testdata/`: Contains data files for testing.
  - `TestReport/`: Stores test execution reports.

## How to Run the Tests

1. **Pre-requisites**: Ensure you have Java, Maven, and a suitable IDE (e.g., IntelliJ, Eclipse) installed.
2. **Clone the Repository**: Clone this project repository to your local machine.
3. **Build the Project**: Navigate to the project directory and run the following Maven command to build the project:
    ```
    mvn clean install
    ```
4. **Run the Tests**: Execute the test cases using Maven:
    ```
    mvn test
    ```
5. **View Reports**: Test execution reports will be generated in the `src/test/resources/TestReport/` directory.

## API Endpoints Covered

### FindByStatus

- **Endpoint**: `/pet/findByStatus`
- **Description**: Finds pets by their status.
- **Supported Statuses**: Available, Pending, Sold.

### CreatePet

- **Endpoint**: `/pet`
- **Description**: Creates a new pet in the store.

## Data-Driven Testing

The project leverages data-driven testing by using data from Excel files. The `ExcelUtilities.java` class handles reading and managing this data, while `DataProviders.java` supplies the data to the test methods.

## Reporting

Test execution results are captured using Extent Reports, and reports are stored in the `TestReport` directory for review.

## Contributions

Feel free to fork the repository, make contributions, and raise pull requests. All contributions are welcome!

