package utills;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class Jsonutil {
	
	@DataProvider(name = "jsondata")
	public static Object[][] jsondata(String filepath) throws IOException {
		String jsoncontent = new String(Files.readAllBytes(Paths.get(System.getProperty("user.dir") + filepath)));
		
		Type type = new TypeToken<List<HashMap<String, String>>>(){}.getType();
		List<HashMap<String, String>> data = new Gson().fromJson(jsoncontent, type);
		
		Object[][] table = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			table[i][0] = data.get(i);
		}
		return table;
		
	}
	
}
