package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException {

		String path = ".\\testData\\Opencart_LoginData.xlsx"; // taking excel file

		ExcelUtility util = new ExcelUtility(path); // creating an object of Excel Utility and passing path of the excel

		int totalRows = util.getRowCount("sheet1"); // Finding number of rows
		int totalColumns = util.getCellCount("sheet1", 1); // Finding number of columns 

		String loginData[][] = new String[totalRows][totalColumns];

		for (int i = 1; i <= totalRows; i++) {

			for (int j = 0; j < totalColumns; j++) {

				loginData[i - 1][j] = util.getCellData("sheet1", i, j);

			}

		}

		return loginData;

	}

}
