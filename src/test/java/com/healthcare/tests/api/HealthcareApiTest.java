package com.healthcare.tests.api;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class HealthcareApiTest {
    @BeforeClass
    public void setupEndpoints() {
        RestAssured.baseURI = "https://api.cortex-practice-management.com/v2";
    }
    @Test
    public void testInsuranceGatewayEligibilityAPI() {
        given()
            .header("Content-Type", "application/json")
            .body("{\"subscriberId\":\"SUB-7762\", \"payerCode\":\"AETNA\"}")
        .when()
            .post("/eligibility/check")
        .then()
            .statusCode(200)
            .body("activeCoverage", equalTo(true))
            .body("copayAmount", equalTo(20));
    }
}
