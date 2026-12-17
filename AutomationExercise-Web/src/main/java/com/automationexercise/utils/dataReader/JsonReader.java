package com.automationexercise.utils.dataReader;

import com.automationexercise.utils.logs.LogsManager;
import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {
    // 1. Initialize the final path variable (adjust folder path if needed)
    private final String test_data_path = "src/test/resources/test-data/";

    String jsonReader;
    String jsonFileName;

    public JsonReader(String jsonFileName) {
        this.jsonFileName = jsonFileName;
        // 2. Use try-with-resources to automatically close FileReader
        try (FileReader reader = new FileReader(test_data_path + jsonFileName + ".json")) {
            JSONObject data = (JSONObject) new JSONParser().parse(reader);
            jsonReader = data.toJSONString();
        } catch (Exception e) {
            LogsManager.error("Error Reading json file ", jsonFileName, e.getMessage());
            jsonReader = "{}";
        }
    }

    // valid.username
    public String getJsonData(String jsonPath) {
        try {
            // 3. Safely convert any JSON value type (String, Integer, Boolean) to String
            Object value = JsonPath.read(jsonReader, jsonPath);
            return String.valueOf(value);
        } catch (Exception e) {
            LogsManager.error("Error getting JsonData ", jsonPath, e.getMessage());
            return "";
        }
    }
}
