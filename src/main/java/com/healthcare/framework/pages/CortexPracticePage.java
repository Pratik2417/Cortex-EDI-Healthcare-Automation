package com.healthcare.framework.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CortexPracticePage {
    private WebDriver driver;
    
    private By patientMenu = By.id("menu-patient-reg");
    private By patNameInput = By.name("patientName");
    private By registerBtn = By.id("btn-register-submit");
    private By insuranceDropdown = By.name("insuranceProviderId");
    private By checkEligibilityBtn = By.id("btn-verify-eligibility");
    private By claimStatusText = By.className("claim-processing-indicator");

    public CortexPracticePage(WebDriver driver) { this.driver = driver; }

    public void registerNewPatient(String name, String insuranceId) {
        driver.findElement(patientMenu).click();
        driver.findElement(patNameInput).sendKeys(name);
        driver.findElement(insuranceDropdown).sendKeys(insuranceId);
        driver.findElement(registerBtn).click();
    }
    public void triggerEligibilityVerification() {
        driver.findElement(checkEligibilityBtn).click();
    }
    public String getClaimProcessingStatus() {
        return driver.findElement(claimStatusText).getText();
    }
}
