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
    private static final String API_KEY;

    static {
        String url;
        String key;
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(CONFIG_PATH));
            url = properties.getProperty("base.url");
            key = properties.getProperty("api.key");
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties from: " + CONFIG_PATH, e);
        }
        BASE_URL = url;
        API_KEY = key;
    }

    // -- HTTP Methods --

    public static Response post(String endpoint, String tcKey) {
        String body = getJson(tcKey);
        System.out.println("POST URL: " + BASE_URL + endpoint);
        System.out.println("POST Body: " + body);
        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("api-key", API_KEY)
                .body(body)
                .post(endpoint);
        System.out.println("POST Status: " + response.statusCode());
        System.out.println("POST Response: " + response.getBody().asString());
        return response;
    }

    public static Response postWithBody(String endpoint, String body) {
        System.out.println("POST URL: " + BASE_URL + endpoint);
        System.out.println("POST Body: " + body);
        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("api-key", API_KEY)
                .body(body)
                .post(endpoint);
        System.out.println("POST Status: " + response.statusCode());
        System.out.println("POST Response: " + response.getBody().asString());
        return response;
    }

    public static Response get(String endpoint) {
        System.out.println("GET URL: " + BASE_URL + endpoint);
        Response response = given()
                .baseUri(BASE_URL)
                .header("api-key", API_KEY)
                .get(endpoint);
        System.out.println("GET Status: " + response.statusCode());
        System.out.println("GET Response: " + response.getBody().asString());
        return response;
    }

    public static Response put(String endpoint, String tcKey) {
        String body = getJson(tcKey);
        System.out.println("PUT URL: " + BASE_URL + endpoint);
        System.out.println("PUT Body: " + body);
        Response response = given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .header("api-key", API_KEY)
                .body(body)
                .put(endpoint);
        System.out.println("PUT Status: " + response.statusCode());
        System.out.println("PUT Response: " + response.getBody().asString());
        return response;
    }

    public static Response delete(String endpoint) {
        System.out.println("DELETE URL: " + BASE_URL + endpoint);
        Response response = given()
                .baseUri(BASE_URL)
                .header("api-key", API_KEY)
                .delete(endpoint);
        System.out.println("DELETE Status: " + response.statusCode());
        System.out.println("DELETE Response: " + response.getBody().asString());
        return response;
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