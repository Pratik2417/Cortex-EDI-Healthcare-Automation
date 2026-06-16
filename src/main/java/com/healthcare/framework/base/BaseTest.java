package com.healthcare.framework.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage.window().maximize();
        driver.manage.timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://sandbox.cortex-edi-demo.com/login");
    }
    @AfterMethod
    public void tearDown() { if(driver != null) { driver.quit(); } }
}
