package utils;

import org.testng.annotations.DataProvider;

public class DataUtils {
	    @DataProvider(indices = {1,0},parallel = true)
		public String[][] getData() {
		    String[][] data = new String[3][2];
			data[0][0] = "sathish123@gamil.com";
			data[0][1] = "sathish123";
			
			data[1][0] = "vijay123@gamil.com";
			data[1][1] = "vijay123";
			
			data[2][0] = "suresh123@gamil.com";
			data[2][1] = "suresh123";
			
			return data;
		}
}
