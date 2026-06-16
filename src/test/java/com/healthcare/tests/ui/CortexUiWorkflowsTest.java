package com.healthcare.tests.ui;
import com.healthcare.framework.base.BaseTest;
import com.healthcare.framework.pages.CortexPracticePage;
import com.healthcare.framework.utilities.HealthDbUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CortexUiWorkflowsTest extends BaseTest {
    @Test
    public void testPatientRegistrationAndEligibilityLifecycle() {
        CortexPracticePage cortexApp = new CortexPracticePage(driver);
        
        cortexApp.registerNewPatient("Alan Turing", "BCBS-9912");
        cortexApp.triggerEligibilityVerification();
        
        String claimState = cortexApp.getClaimProcessingStatus();
        Assert.assertTrue(claimState.contains("ELIGIBILITY_CONFIRMED"));
        
        double outstandingBalance = HealthDbUtils.verifyBillingBalance("PAT-5542");
        Assert.assertEquals(outstandingBalance, 150.00, "Accounts Receivable mismatch detected.");
    }
}
