
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.apache.hc.core5.util.Identifiable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.amazon.in/");
        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("amazon")){
            System.out.print("Test Case Pass : URL contains amazon text in it");
        }else{
            System.out.print("Test Case Fail : URL does not contains amazon text in it");
        }
               
        System.out.println("end Test case: testCase01");
    }

    public void testCase02(){
        System.out.println("Start Test case: testCase02");
        String searchTerm = "laptop";

        WebElement searchbar = driver.findElement(By.id("twotabsearchtextbox"));
        searchbar.sendKeys(searchTerm);
        driver.findElement(By.id("nav-search-submit-button")).click();
        String productTitle = driver.findElement(By.xpath("(//a[contains(@class,'s-line-clamp-3')])[1]")).getText();
        if(productTitle.toLowerCase().contains(searchTerm)){
            System.out.print("Test Case Pass : Product title contains Search term in it");
        }else{
            System.out.print("Test Case Fail : Product title does not contains Search term in it");
        }
        System.out.println("end Test case: testCase02");

    }
    public void testCase03(){

        System.out.println("Start Test case: testCase03");
        driver.get("https://www.amazon.in/");
        driver.findElement(By.xpath("//a[@data-csa-c-content-id='nav_cs_electronics']")).click();
        String currentUrl = driver.getCurrentUrl();

        if(currentUrl.contains("electronics")){
            System.out.print("Test Case Pass : URL contains electronics text in it");
        }else{
            System.out.print("Test Case Fail : URL does not electronics amazon text in it");
        }
               
        System.out.println("end Test case: testCase03");

    }

}

