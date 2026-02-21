package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class TestDataReader {
    private static JsonNode data;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            data = mapper.readTree(new File("src/test/resources/testdata/users.json"));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data");
        }
    }

    public static String getUser(String userType, String field) {
        return data.get(userType).get(field).asText();
    }
    public static JsonNode getCheckoutData() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readTree(new File("src/test/resources/testdata/checkout.json"));
        } catch (IOException e) {
            throw new RuntimeException("Failed to load checkout data");
        }
    }
}
