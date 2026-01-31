import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class LocalizationDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        options1.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        options1.setExperimentalOption("excludeSwitches", Arrays.asList("enable-automation")); options1.setExperimentalOption("useAutomationExtension", false);


        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        ((JavascriptExecutor) driver).executeScript( "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})" );


        DevTools devTools = driver.getDevTools();

        devTools.createSession();

        Map<String,Object> coordinates = new HashMap<String,Object>();
        // 40 3 for spain

        coordinates.put("latitude",17);

        coordinates.put("longitude",78);

        coordinates.put("accuracy",1);

        driver.executeCdpCommand("Emulation.setGeolocationOverride",coordinates);

        driver.get("http://google.com");
        Thread.sleep(2000);

        driver.findElement(By.name("q")).sendKeys("netflix", Keys.ENTER);
        Thread.sleep(2000);


        driver.findElements(By.cssSelector(".LC20lb")).get(0).click();

        String title = driver.findElement(By.cssSelector(".our-story-card-title")).getText();

        System.out.println(title);


    }
}










