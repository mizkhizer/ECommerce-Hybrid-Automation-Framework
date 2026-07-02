package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ConfigReader;


public class BaseUI 
{

    protected WebDriver driver;

    @BeforeMethod
    public void setupBrowser() 
    {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(
        		ConfigReader.getProperty("implicit.wait"))));
                
        driver.get(ConfigReader.getProperty("ui.url")); 

     }
    
    
    @AfterMethod
    public void tearDown() 
    {

        if(driver != null) 
        {

            driver.quit();

        }

    }

}










