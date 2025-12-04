package sample.copy;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class HomeDashboard {

    public static void main(String[] args)
    {
        // TODO Auto-generated method stub

        // Setting up the base URL (Application URL - considered as endpoint)
        RestAssured.baseURI = "https://api.dev.c6insights.com";
   
        // Passing the credentials for the user 
        String requestBody = "{\n" +
                "  \"emailId\": \"Geotabmain25@gmail.com\",\n" +
                "  \"password\": \"Darby@2025\"\n" +
                "}";
        
        // Generate the user token for all API's use
        String token = given()
                    .header("Content-Type", "application/json")
                    .body(requestBody)
                .when()
                    .post("/v1/tokens")
                .then()
                    .statusCode(200)
                    .extract()
                    .path("accessToken");
         
        // Printing the Token of the user 
        System.out.println("\n Access Token Generated for use of API's :\n" + token);
        
//        // Token is given for the API below
//        String token="Bearer eyJhbGciOiJIUzM4NCJ9.eyJfdSI6IjcwZGMyZjkzLTJjZTAtNDZlMS05YTg1LTA1ZTVhYWQ5ZTE4OSIsIl9uIjoiR0VPVEFCIiwiX3V0IjoiU1VQRVJfVVNFUiIsIl9wdCI6IkZSRUUiLCJfYyI6MjUwOTE5MSwiX2NuIjoiR2VvdGFiIE1haW4iLCJfb3kiOjIwMjUsIl9hIjpbIkNVXzEyMzQiLCJVUl8xMjM0IiwiVkVfMTIzNCIsIkRCXzEyMzQiLCJPUl8xMjM0IiwiUkxfMTIzNCIsIlJQXzEyMzQiLCJJTl8xMjM0IiwiU01fMTIzNCIsIk1SXzEyMzQiLCJQQl8xMjM0IiwiVFNQXzEyMzQiXSwianRpIjoiMDNlNzFlM2YtZGVkMS00MWY4LWI3YzYtMjY5ZThhNmQ5YTZmIiwiaWF0IjoxNzYyODU5NjQxLCJleHAiOjE3NjI5NDM2NDF9.WSja1ouH0KYp0wdCOrAvdIEQmcjDd6MYw0ORwbySclHcyVy1xfkNeRVkuF1A96nw";

        // HOME DASHBOARD API'S
        System.out.println("*************HOME DASHBOARD API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Fleet-Overview
        callget("v1/vehicles/dashboards/fleet-overview", token, "Fleet-Overview API");

        // Calling API 3 > start date API
        callget("v1/reports/customer/data/start-date", token, "Start Date API");

        // Calling API 4 > Take Action API
        callget("v1/simulator/take-action", token, "Take Action API");

        // Calling API 5 > Carbon Footprint
        callget("v1/dashboards/home/carbon-footprint", token, "Carbon - Footprint API ");

        // Calling API 6 > Start and end date
        callget("v1/dashboards/home/analytics?startDate=2025-08&endDate=2025-10",token, "Start and end date API");

        // VEHICLE DASHBOARD API'S
        System.out.println("*************VEHICLE DASHBOARD API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Active vehicles API
        callget("v1/dashboards/notification/active", token, "Active vehicles API");

        // Calling API 3 > Fleet - overview API
        callget("v1/vehicles/dashboards/fleet-overview", token, "Fleet-Overview API");

        // Calling API 4 > Count of replaceability API
        callget("v1/vehicles/replaceability/count", token, "Count API");

        // Calling API 5 > Replaceability status API
        callget("v1/simulator/electrification/estimated-annual-impact?replaceabilityStatus=3", token, "Replaceability Status API");

        // Calling API 6 > Replaceability status API
        callget("v1/simulator/electrification/estimated-annual-impact?replaceabilityStatus=4", token, "Replaceability Status API");

        // Post method > Calling API 7 > Vehicle dashboard
        String jsonBody = "{\n" +
                "  \"limit\": 10,\n" +
                "  \"offset\": 330,\n" +
                "  \"page\": 0\n" +
                "}";

        callpost("v1/vehicles/dashboards", token, "Vehicle Dashboard API", jsonBody);

        // FUEL DASHBOARD API's
        System.out.println("*************FUEL DASHBOARD API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Fuel breakdown API
        callget("v1/dashboards/fuel/fuel-breakdown?startDate=2025-08&endDate=2025-10",token,"Fuel Breakdown API");

        // Calling API 3 > Efficiency status API
        callget("v1/vehicles/dashboards/efficiency-status",token,"Efficiency status API");

        // Calling API 4 > Fuel price API
        callget("v1/dashboards/fuel/fuel-price?state=US",token,"Fuel price API");

        // Calling API 5 > Start date API
        callget("v1/reports/customer/data/start-date",token,"Start date API");

        // Calling API 6 > Driving behavior API
        callget("v1/dashboards/fuel/driving-behaviour",token,"Driving behavior API");

        // Calling API 7 > Fuel feed API
        callget("v1/dashboards/fuel/fuel-feed?startDate=2025-08&endDate=2025-10",token,"Fuel Feed API");

        // EMISSION DASHBOARD API's
        System.out.println("*************EMISSION DASHBOARD API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Sankey API
        callget("v1/dashboards/emission/sankey",token,"Sankey API");

        // Calling API 3 > MSA API
        callget("v1/vehicles/msa",token,"MSA API");

        // Calling API 4 > Roadmap API
        callget("v1/dashboards/emission/roadmap",token,"Roadmap API");

        // Calling API 5 > Air pollutant Emission API
        callget("v1/dashboards/emission/air-pollutant-emissions",token,"Air pollutant Emission API");

        // Calling API 6 > Summary API
        callget("v1/dashboards/emission/summary",token,"Summary API");

        // Calling API 7 > AQI API
        callget("v1/vehicles/msa/19820/aqi",token,"AQI API");

        // IMPACT DASHBOARD API's
        System.out.println("*************IMPACT DASHBOARD API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Roadmap API
        callget("v1/dashboards/emission/roadmap",token,"Roadmap API");

        // Calling API 3 > Carbon Reduction API
        callget("v1/dashboards/impact/carbon-reduction",token,"Carbon Reduction API");

        // Calling API 4 > Averted Emission API
        callget("v1/dashboards/impact/averted-emissions",token,"Averted Emission API");

        // Calling API 5 > Tech-Avoidable-Fuel API
        callget("v1/simulator/technology/tech-avoided-fuel",token,"Tech-Avoidable-Fuel API");

        // REPORTS - EMISSION API's
        System.out.println("*************REPORTS - EMISSION API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Start-Date API
        callget("v1/reports/customer/data/start-date",token,"Start-Date API");

        // Calling API 3 > Lifecycle Emission API
        callget("v1/reports/emission/lifecycle-emissions?year=2023&startMonth=1&endMonth=12",token,"Lifecycle Emission API");

        // Calling API 4 > Talipipe Emission API
        callget("v1/reports/emission/tailpipe-emissions?year=2023&startMonth=1&endMonth=12",token,"Talipipe Emission API");

        // Calling API 5 > Lifecycle Emission API
        callget("v1/reports/emission/tailpipe-emissions?year=2024&startMonth=1&endMonth=12",token,"Lifecycle Emission API");

        // Calling API 6 > Talipipe Emission API
        callget("v1/reports/emission/lifecycle-emissions?year=2024&startMonth=1&endMonth=12",token,"Talipipe Emission API");

        // Calling API 7 > Lifecycle Emission API
        callget("v1/reports/emission/lifecycle-emissions?year=2025&startMonth=1&endMonth=12",token,"Lifecycle Emission API");

        // Calling API 8 > Talipipe Emission API
        callget("v1/reports/emission/tailpipe-emissions?year=2025&startMonth=1&endMonth=12",token,"Talipipe Emission API");

        // REPORTS - FUELCOST API's
        System.out.println("*************REPORTS - FUELCOST API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Start-Date API
        callget("v1/reports/customer/data/start-date",token,"Start-Date API");

        // Calling API 3 > FuelCost Reports API
        callget("v1/reports/fuel-cost/by-month?year=2023&startMonth=1&endMonth=12",token,"FuelCost Reports API");

        // Calling API 4 > FuelCost Reports API
        callget("v1/reports/fuel-cost/by-month?year=2024&startMonth=1&endMonth=12",token,"FuelCost Reports API");

        // Calling API 5 > FuelCost Reports API
        callget("v1/reports/fuel-cost/by-month?year=2025&startMonth=1&endMonth=12",token,"FuelCost Reports API");

        // REPORTS - FUEL EFFICICENCY API's
        System.out.println("*************REPORTS - FUEL EFFICICENCY API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Start-Date API
        callget("v1/reports/customer/data/start-date",token,"Start-Date API");

        // Calling API 3 > Fuel Efficiency reports API
        callget("v1/reports/fuel-efficiency?page=0&limit=10&month=10&year=2025",token,"Fuel Efficiency Reports API");
        
        // REPORTS - CUSTOM REPORTS API's
        System.out.println("*************REPORTS - CUSTOM REPORTS API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Start-Date API
        callget("v1/reports/customer/data/start-date",token,"Start-Date API");

        // Calling API 3 > Custom Reports Dropdown API
        callget("v1/reports/custom/dropdowns",token,"Custom Reports Dropdown API");
        
        // MARKETING - PUBLIC DASHBOARD API's
        System.out.println("*************MARKETING - PUBLIC DASHBOARD API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Setting API
        callget("v1/users/sustainability-marketing/dashboard/settings",token,"Setting API");

        // MARKETING - BADGES API's
        System.out.println("*************MARKETING - BADGES API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API (considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Tracking id  API
        callget("v1/marketing/badge/generate/tracking-id",token,"Tracking Id API");
        
        // MARKETING - ANALYTICS API's
        System.out.println("*************MARKETING - ANALYTICS API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Count of days API
        callget("v1/marketing/analytics/page/count?days=30",token,"Count of days API");

        // Calling API 3 > Summary Count API
        callget("v1/marketing/analytics/page/summary?days=30",token,"Summary count API");

        // Calling API 4 > Count API
        callget("v1/marketing/analytics/company/url/click/count",token,"Count API");
        
        // MARKETING - MEDIA CONTENT API's
        System.out.println("*************MARKETING - MEDIA CONTENT API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > Settings API ( considered as apiName)
        callget("v1/users/sustainability-marketing/dashboard/settings",token, "Settings API");

        // ACTIONS - INCENTIVES API's
        System.out.println("*************ACTIONS - INCENTIVES API's*************");
        System.out.println("*****************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Country count API
        callget("v1/vehicles/by-state/count?country=US",token,"Country count API");

        // Calling API 3 > State incentive API
        callget("v1/vas/incentives/state-incentives?stateName=Georgia",token,"State incentive API");
        
        // ACTIONS - DRIVING BEHAVIOR API's
        System.out.println("*************ACTIONS - DRIVING BEHAVIOR API's*************");
        System.out.println("**********************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Driving behavior API
        callget("v1/dashboards/fuel/driving-behaviour",token,"Driving behavior API");

        // Calling API 3 > Efficiency status API
        callget("v1/vehicles/dashboards/efficiency-status",token,"Efficiency status API");

        // Calling API 4 > Start Date  API
        callget("v1/reports/customer/data/start-date",token,"Start Date API");

        // Calling API 5 > Driver Details API
        callget("v1/dashboards/fuel/driver-details?page=0&limit=10",token,"Driver Details API");
        
        // ACTIONS - ALTERNATE FUEL API's
        System.out.println("*************ACTIONS - ALTERNATE FUEL API's*************");
        System.out.println("**********************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Header > Count of each fuel types API
        callget("v1/simulator/fuel/headers?isDefault=true",token,"Header API");

        // Calling API 3 > Alternate fuel type and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Diesel&newFuelType=B5&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 4 > Alternate fuel type and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Diesel&newFuelType=B20&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 5 > Alternate fuel type and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Diesel&newFuelType=B99/100&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 6 > Alternate fuel type 6and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Diesel&newFuelType=CNG&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 7 > Alternate fuel type and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Diesel&newFuelType=R99&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 8 > Alternate fuel type and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Gasoline&newFuelType=E15&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 9 > Alternate fuel type and fuel grade of current and new API
        callget("v1/simulator/fuel/alternatives?currentFuelType=Gasoline&newFuelType=LPG&state=California&vehicleDutyType=MEDIUM",token,"Alternate Fuel Type and fuel grade API");

        // Calling API 10 > Fuel Type Id of particular duty type API
        callget("v1/simulator/fuel?state=California&vehicleDutyType=MEDIUM&lowCiFuel=true&page=0&limit=10",token,"Fuel with state API");
        
        // Calling API 11 > Fuel Type Id of particular duty type API
        callget("v1/simulator/fuel?fuelType=Gasoline&state=California&vehicleDutyType=MEDIUM&lowCiFuel=true&page=0&limit=10",token,"Fuel with state API");
        
        // Calling API 12 > Fuel Type Id of particular duty type API
        callget("v1/simulator/fuel?fuelType=Diesel&state=California&vehicleDutyType=MEDIUM&lowCiFuel=true&page=0&limit=10",token,"Fuel with state API");
        
        // Calling API 13 > Fuel Type Id of particular duty type API
        callget("v1/simulator/fuel?fuelType=Flex Fuel&state=California&vehicleDutyType=MEDIUM&lowCiFuel=true&page=0&limit=10",token,"Fuel with state API");
        
        
        // ACTIONS - TECHNOLOGY API's
        System.out.println("*************ACTIONS - TECHNOLOGY API's*************");
        System.out.println("**********************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");

        // Calling API 2 > Supported technologies based on each technology with technology id > Count of each fuel types API
        callget("v1/simulator/technology/supported-technologies",token,"Supported Technologies API");

        // Calling API 3 > Each technology details of check box selection API
        callget("v1/simulator/technology",token,"Technology API");

        // Calling API 4 > Fleet level API
        callget("v1/simulator/technology/fleet?state=California&vehicleDutyType=HEAVY",token,"Fleet level API");

        // Calling API 5 > Header > The count of the vehicles for each of technology API
        callget("v1/simulator/technology/vehicles/header?state=California&vehicleDutyType=HEAVY",token,"Header > Count of vehicles in vehicle level for each technology API ");

        // Calling API 6 > Vehicle-Level for each technology Id API
        callget("v1/simulator/technology/vehicles?state=California&vehicleDutyType=HEAVY&techOptionId=101",token,"Vehicle-Level API");
        
        // Calling API 7 > Vehicle-Level for each technology Id API
        callget("v1/simulator/technology/vehicles?state=California&vehicleDutyType=HEAVY&techOptionId=201",token,"Vehicle-Level API");
        
        // Calling API 8 > Vehicle-Level for each technology Id API
        callget("v1/simulator/technology/vehicles?state=California&vehicleDutyType=HEAVY&techOptionId=301",token,"Vehicle-Level API");
        
        // Calling API 9 > Vehicle-Level for each technology Id API
        callget("v1/simulator/technology/vehicles?state=California&vehicleDutyType=HEAVY&techOptionId=401",token,"Vehicle-Level API");
        
        // Calling API 10 > Vehicle-Level for each technology Id API
        callget("v1/simulator/technology/vehicles?state=California&vehicleDutyType=HEAVY&techOptionId=501",token,"Vehicle-Level API");
        
        // Calling API 11 > Vehicle-Level for each technology Id API
        callget("v1/simulator/technology/vehicles?state=California&vehicleDutyType=HEAVY&techOptionId=601",token,"Vehicle-Level API");
        
        // ACTIONS - SIMULATORS API's
        System.out.println("*************ACTIONS - SIMULATORS API's*************");
        System.out.println("**********************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");
        
        // Calling API 2 > Electrification API 
        String jsonBody2= "{\n" +
        		"  \"defaultFilter\": true\n" +
        		"}";
        
        callpost("v1/simulator/electrification", token, "Electrification API", jsonBody2);
        
        // ACTIONS - OFFSETS API's
        System.out.println("*************ACTIONS - OFFSETS API's*************");
        System.out.println("**********************************************************");

        // Calling API 1 > ME API ( considered as apiName)
        callget("v1/users/me",token, "Me API");
        
        // Calling API 2 > Dropdown API 
        callget("v1/orders/offset/dropDown",token, "Dropdown API");

        // Calling API 3 > Details API 
        callget("v1/orders/offset/details?year=2025",token, "Details API");
        
        // Calling API 4 > Details API 
        callget("v1/orders/offset/climate/details?year=2025",token, "Details API");

        // Calling API 5 > Roadmap API 
        callget("v1/dashboards/emission/roadmap",token, "Dropdown API");

        // Calling API 6 > Portfolio details API 
        callget("v1/orders/portfolio/overview",token, "Overview API");
        
        // Calling API 7 > History of offset API 
        callget("v1/orders/offset/history?page=0&limit=10",token, "History of offset 2025 API");

        // To know the API is executed
        System.out.println("\n All API's are executed");

    }

    private static void callpost(String endPoint, String token, String apiName, String requestBody)
    {
        System.out.println("*************************************************");
        System.out.println("Calling : " + apiName);

        Response response = given()
//	            .log().all()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + token)
                .body(requestBody)
                .when().post(endPoint);

        int statusCode = response.getStatusCode();
        String responseBody=response.getBody().asPrettyString();
        
        if (statusCode == 200)
        {
            System.out.println("\n" + apiName + " Passed Successfully with status code " + statusCode + "\n");
        }
        else
        {
            System.out.println("\n" + apiName + " Failed Execution with status code " + statusCode + "\n");
        }
    }

    private static void callget(String endPoint, String token, String apiName)
    {
        // TODO Auto-generated method stub

        //Calling the API's as a APIName
        System.out.println("*****************************************************");
        System.out.println("Calling: " + apiName);

        // Gets the detailed logs for the apiNAme
        Response response=given()
//		    		.log().all()
                .header("Authorization", "Bearer " + token)
                .when().get(endPoint);

        // Gets the status code and response body to print
        int statusCode=response.getStatusCode();
        String responseBody=response.getBody().asPrettyString();

//		 // Prints the Status code and response body ( need to print the response body then enable it
//		 System.out.println("Status Code : " + statusCode);
//		 System.out.println("Response Body : " + responseBody);

        // Checks the status code if the status is Pass or Fail
        if(statusCode==200)
        {
            System.out.println("\n " + apiName + " passed Successfully with status code " + statusCode + "\n");
        }
        else
        {
            System.out.println("\n " + apiName + " Failed with status code " + statusCode + "\n" );
        }

    }
}


