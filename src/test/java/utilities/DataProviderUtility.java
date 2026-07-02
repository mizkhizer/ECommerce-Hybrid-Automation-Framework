package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;


public class DataProviderUtility 
{

    @DataProvider(name = "loginData")
    public Object[][] loginData() throws IOException 
    {

        return ExcelUtility.getSheetData("src/test/resources/Login.xlsx","Sheet1");

    }

    
    
    @DataProvider(name = "productSearchData")
    public Object[][] productSearchData() throws IOException 
    {

        return ExcelUtility.getSheetData("src/test/resources/ProductSearch.xlsx","Sheet1");
  
    }

}


