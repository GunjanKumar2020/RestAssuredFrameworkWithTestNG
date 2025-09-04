package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	
	
	@DataProvider(name="APIUserTestData") // This is name of dataProvider which can be used executing with @Test(dataProvide)
	public String [][] getAllData() throws IOException
	{
		String path=".//testData//UserAPITestData.xlsx";//taking xls file from testData folder
		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("UserData");	
		int totalcols=xlutil.getCellCount("UserData",1);
				
		String apiData[][]=new String[totalrows][totalcols];//created for two dimension array which can store the data user and password
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
		{		
			for(int j=0;j<totalcols;j++)  //0    i is rows j is col
			{
				apiData[i-1][j]= xlutil.getCellData("UserData",i, j);  //1,0 - i-1 means reading data from 0th Index.
			}
		}
	return apiData; //returning two dimension array
				
	}
	
	@DataProvider(name="UserNames") // This is name of dataProvider which can be used executing with @Test(dataProvide)
	public String [] getUserNames() throws IOException
	{
		String path=".//testData//UserAPITestData.xlsx";//taking xls file from testData folder
		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for XLUtility
		
		int totalrows=xlutil.getRowCount("UserData");	
		
				
		String apiData[]=new String[totalrows];//created for two dimension array which can store the data user and password
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl storing in two deminsional array
		{		
				apiData[i-1]= xlutil.getCellData("UserData",i, 1);  //1,0 - i-1 means reading data from 0th Index.
			
		}
	return apiData; 
				
	}
	
	
}
