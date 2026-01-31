import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

import java.util.List;

public class LogJavaScriptErrorDemo {

    public static void main(String[] args) {

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");

        driver.findElement(By.linkText("Browse Products")).click();

        driver.findElement(By.partialLinkText("Selenium")).click();

        driver.findElement(By.cssSelector(".add-to-cart")).click();

        driver.findElement(By.linkText("Cart")).click();

        driver.findElement(By.id("exampleInputEmail1")).clear();

        driver.findElement(By.id("exampleInputEmail1")).sendKeys("2");

        LogEntries entries = driver.manage().logs().get(LogType.BROWSER);

        List<LogEntry> logs = entries.getAll();

        for (LogEntry e:logs)
        {
            System.out.println(e);
        }


    }
}
