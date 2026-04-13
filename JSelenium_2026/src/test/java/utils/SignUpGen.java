package utils;

import org.testng.annotations.DataProvider;

public  class SignUpGen {

	
		@DataProvider(indices = {1,0},parallel = true)
		public static String[][] getdata() {
		    String[][] excelData = ReadExcel1.getExcelData();
//			String[][] data = new String[3][2];
//			data[0][0] = "sathish@gmail.com";
//			data[0][1] = "sathish123";
//			data[1][0] = "sarathy@gmail.com";
//			data[1][1] = "sarathy123";
//			data[2][0] = "saranya@gmail.com";
//			data[2][1] = "saranya123";
			return excelData;

		}


	

}
