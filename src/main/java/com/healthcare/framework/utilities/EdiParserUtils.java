package com.healthcare.framework.utilities;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class EdiParserUtils {
    public static Map<String, String> parseEdiSegments(String filePath) {
        Map<String, String> segments = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] rawTokens = line.split("~");
                for (String token : rawTokens) {
                    String[] elements = token.split("\\\\*");
                    if (elements.length > 1) {
                        segments.put(elements[0], token);
                    }
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return segments;
    }
}
