import com.google.common.collect.ImmutableList;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v114.network.Network;

import java.util.Optional;

public class BlockUnwantedNetworkRequest {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        DevTools devTools = driver.getDevTools();

        devTools.createSession();

        devTools.send(Network.enable(Optional.empty(),Optional.empty(),Optional.empty()));

        devTools.send(Network.setBlockedURLs(ImmutableList.of("*.jgp","*.css")));

        long starttime = System.currentTimeMillis();

        //System.out.println(System.currentTimeMillis());

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");

        driver.findElement(By.linkText("Browse Products")).click();

       driver.findElement(By.linkText("Selenium")).click();

       driver.findElement(By.cssSelector(".add-to-cart")).click();

       System.out.println(driver.findElement(By.cssSelector("p")).getText());

       long endtime = System.currentTimeMillis();

       System.out.println(System.currentTimeMillis());

       long difference = endtime-starttime;

        System.out.println("Difference between starttime and endtime = "+difference);

    }
}
