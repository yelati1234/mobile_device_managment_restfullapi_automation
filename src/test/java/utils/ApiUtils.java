package utils;

import io.restassured.response.Response;
import org.json.JSONObject;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class ApiUtils {

    private static final String PROJECT_ROOT = System.getProperty("user.dir");
    private static final String CONFIG_PATH = PROJECT_ROOT + "/src/test/resources/config.properties";
    private static final String TEST_DATA_PATH = PROJECT_ROOT + "/src/test/resources/testdata/test-data.json";
    private static final String BASE_URL;

    static {
        String url;
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(CONFIG_PATH));
            url = properties.getProperty("base.url");
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties from: " + CONFIG_PATH, e);
        }
        BASE_URL = url;
    }

    // -- HTTP Methods --

//    public static Response post(String endpoint, String tcKey) {
//        return given()
//                .baseUri(BASE_URL)
//                .header("Content-Type", "application/json")
//                .body(getJson(tcKey))
//                .post(endpoint);
//    }

    public static Response post(String endpoint, String tcKey) {
        String body = getJson(tcKey);
        System.out.println("URL: " + BASE_URL + endpoint);
        System.out.println("Body: " + body);
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(body)
                .post(endpoint);
    }

    public static Response postWithBody(String endpoint, String body) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(body)
                .post(endpoint);
    }

    public static Response get(String endpoint) {
        return given()
                .baseUri(BASE_URL)
                .get(endpoint);
    }

    public static Response put(String endpoint, String tcKey) {
        return given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(getJson(tcKey))
                .put(endpoint);
    }

    public static Response delete(String endpoint) {
        return given()
                .baseUri(BASE_URL)
                .delete(endpoint);
    }

    // -- Data Methods --

    public static String getJson(String tcKey) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(TEST_DATA_PATH)));
            JSONObject allData = new JSONObject(content);
            return allData.getJSONObject(tcKey).toString();
        } catch (IOException e) {
            throw new RuntimeException("Could not read test-data.json from: " + TEST_DATA_PATH, e);
        } catch (Exception e) {
            throw new RuntimeException("Could not find key: " + tcKey + " in test-data.json", e);
        }
    }

    public static String getJsonValue(String tcKey, String field) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(TEST_DATA_PATH)));
            JSONObject allData = new JSONObject(content);
            return allData.getJSONObject(tcKey).getString(field);
        } catch (IOException e) {
            throw new RuntimeException("Could not read test-data.json from: " + TEST_DATA_PATH, e);
        } catch (Exception e) {
            throw new RuntimeException("Could not find field: " + field + " in " + tcKey, e);
        }
    }

}
