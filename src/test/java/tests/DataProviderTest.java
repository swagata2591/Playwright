package tests;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

public class DataProviderTest {
    @DataProvider(name="jsondata")
    public Object[][] data() throws IOException {
        String jsoncontent = new String(Files.readAllBytes(Paths.get(System.getProperty("user.dir")+"/src/test/resources/Logindata.json")));
        Type type = new TypeToken<List<HashMap<String,String>>>() {}.getType();
        List<HashMap<String, String>> list = new Gson().fromJson(jsoncontent,type);
        Object[][] table = new Object[list.size()][1];
        for(int i=0;i<list.size();i++){
            table[i][0] = list.get(i);
        }
        return table;
    }
    @Test(dataProvider = "jsondata")
    public void TestwithHashmap(HashMap<String,String> data){
        System.out.println(data.get("email"));
        System.out.println(data.get("password"));

    }



}
