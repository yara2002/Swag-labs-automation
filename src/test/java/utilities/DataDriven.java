package utilities;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;

public class DataDriven {

    public JSONObject jsonReader(String section) throws IOException, ParseException {


        JSONParser parser = new JSONParser();


        Object object = parser.parse(new FileReader("src/test/resources/testData.json"));

        JSONObject jsonObject = (JSONObject) object;


        return (JSONObject) jsonObject.get(section);
    }
}