package utils;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ArrDataProvider3 {
	    @DataProvider(indices = {0,1},parallel = true)
	    @Test
		public  Object[][] getData1() {
	    	 return new Object[][] {
	 	        { new String[]{"sathish0606@gmail.com", "Sathish123*"} },
	 	        { new String[]{"vimal123@gmail.com", "vimal123"} }
	 	    };
	  }
	   

}
