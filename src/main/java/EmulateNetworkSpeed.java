import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v114.network.Network;
import org.openqa.selenium.devtools.v114.network.model.ConnectionType;

import java.util.Optional;

public class EmulateNetworkSpeed {
    public static void main(String[] args) {
        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        DevTools devTools = driver.getDevTools();

        devTools.createSession();

        devTools.send(Network.enable(Optional.empty(),Optional.empty(),Optional.empty()));

        devTools.send(Network.emulateNetworkConditions(false,3000,20000,10000, Optional.of(ConnectionType.ETHERNET)));

        /*

        //For Disabling Internet

        devTools.send(Network.emulateNetworkConditions(true,3000,20000,10000, Optional.of(ConnectionType.ETHERNET)));

        devTools.addListener(Network.loadingFailed(),loadingFailed -> {
            System.out.println(loadingFailed.getErrorText());
            System.out.println(loadingFailed.getTimestamp());
        });


         */

        long starttime = System.currentTimeMillis();

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");

        driver.findElement(By.cssSelector("button[routerlink*='library']")).click();

        long endtime = System.currentTimeMillis();

        long difference = endtime-starttime;

        System.out.println("Difference between starttime and endtime = "+difference);


    }
}
