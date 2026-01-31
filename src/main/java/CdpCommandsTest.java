import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;

import java.util.HashMap;
import java.util.Map;

public class CdpCommandsTest {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        DevTools devTools = driver.getDevTools();

        devTools.createSession();

        Map deviceMetric = new HashMap<>();

        deviceMetric.put("width",600);
        deviceMetric.put("height",1000);
        deviceMetric.put("deviceScaleFactor",50);
        deviceMetric.put("mobile",true);

        driver.executeCdpCommand("Emulation.setDeviceMetricsOverride",deviceMetric);

        driver.get("https://rahulshettyacademy.com/angularAppdemo");

        driver.findElement(By.cssSelector(".navbar-toggler")).click();

        Thread.sleep(3000);

        driver.findElement(By.linkText("Library")).click();
    }
}
