package utils;

public class TestDataUtil {
    public static final String VALID_EMAIL = "fidanqa13@gmail.com";
    public static final String VALID_PASSWORD = "password123";
    public static final String VALID_NAME = "Fidan";

    public static String generateUniqueEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }

}
