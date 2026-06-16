package com.healthcare.tests.edi;
import com.healthcare.framework.utilities.EdiParserUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.FileWriter;
import java.util.Map;

public class EdiTransactionTest {
    @Test
    public void test837HealthcareClaimTransactionSegments() throws Exception {
        String mockEdiPath = "src/test/resources/edifiles/sample_837.edi";
        
        FileWriter fw = new FileWriter(mockEdiPath);
        fw.write("ISA*00* *00*~GS*HC*SENDER*RECEIVER~ST*837*0001~CLM*CLAIM123*500***11:B:1~");
        fw.close();

        Map<String, String> parsedSegments = EdiParserUtils.parseEdiSegments(mockEdiPath);
        
        Assert.assertTrue(parsedSegments.containsKey("ISA"), "Interchange Control Header segment missing.");
        Assert.assertTrue(parsedSegments.containsKey("CLM"), "Claim Information segment missing.");
        Assert.assertTrue(parsedSegments.get("CLM").contains("500"), "Claim submission amount data corrupted.");
    }
}
