package sample.copy;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.mongodb.client.*;
import org.bson.Document;

public class Login {

    public static void main(String[] args) throws InterruptedException {

        //========================== API AUTHENTICATION =================================
        RestAssured.baseURI = "https://api.dev.c6insights.com";

        String requestBody = "{\n" +
                "  \"emailId\": \"Geotabmain25@gmail.com\",\n" +
                "  \"password\": \"Darby@2025\"\n" +
                "}";

        String token = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/v1/tokens")
                .then()
                .statusCode(200)
                .extract()
                .path("accessToken");

        System.out.println("\n🔐 Access Token Generated: " + token);


        //========================== STEP 1 : UI VALUE FETCH =================================
        // Launch Chrome Browser
        WebDriver driver = new ChromeDriver();

        // Maximizing the Window of the browser
        driver.manage().window().maximize();

        // Passing URL in the given browser
        driver.get("https://app.dev.c6insights.com");

        // Delaying the launch of the browser
        Thread.sleep(3000); 

        // Passing Email and Password by using findElement() method 
        driver.findElement(By.name("email")).sendKeys("Geotabmain25@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Darby@2025");

        // Performing click action after passing email and password for login button 
        driver.findElement(By.xpath("//button[@aria-label='Log In']")).click();
        
        Thread.sleep(3000);

        String uiBaseEmissionText = driver.findElement(By.xpath("//span[@id='Baseline Emissions (2025)']")).getText(); // change locator accordingly
        double uiBaseEmission = Double.parseDouble(uiBaseEmissionText);

        System.out.println("\n📌 UI Base Emission Value = " + uiBaseEmission);


        //========================== STEP 2 : DB VALUE FETCH =================================
        
        String customerId = "2509191"; // <<< change to correct customerId
        
        // Connecting to MongoDB
        MongoClient client = MongoClients.create("mongodb://localhost:27017"); // update IP/user if needed
        MongoDatabase db = client.getDatabase("Shilpa");       // update DB name
        MongoCollection<Document> roadmapCollection = db.getCollection("roadmap");

        Document query = new Document("customerId", customerId);
        Document result = roadmapCollection.find(query).first();

        if(result != null) {
            double dbBaseEmission = result.getDouble("baseEmission");

            System.out.println("\n🗄 DB Base Emission Value = " + dbBaseEmission);

            //========================== STEP 3 : VALIDATION =================================
            if(dbBaseEmission == uiBaseEmission) {
                System.out.println("\n✅ MATCH – UI value and DB values are same!");
            } else {
                System.out.println("\n❌ MISMATCH – UI(" + uiBaseEmission + ") != DB(" + dbBaseEmission + ")");
            }
        } else {
            System.out.println("\n❗ No record found for Customer ID: " + customerId);
        }

        driver.quit();
        client.close();
    }
}
