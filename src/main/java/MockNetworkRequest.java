import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v114.fetch.Fetch;

import java.util.Optional;

public class MockNetworkRequest {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        DevTools devTools = driver.getDevTools();

        devTools.createSession();

        devTools.send(Fetch.enable(Optional.empty(),Optional.empty()));

        devTools.addListener(Fetch.requestPaused(),request->{
            if(request.getRequest().getUrl().contains("shetty"))
            {
              String mockedUrl = request.getRequest().getUrl().replace("=shetty","=BadGuy");

              System.out.println(mockedUrl);
              devTools.send(Fetch.continueRequest(
                      request.getRequestId(),
                      Optional.of(mockedUrl),
                      Optional.of(request.getRequest().getMethod()),
                      Optional.empty(),
                      Optional.empty(),
                      Optional.empty()));
            }
            else
            {
                devTools.send(Fetch.continueRequest(
                        request.getRequestId(),
                        Optional.of(request.getRequest().getUrl()),
                        Optional.of(request.getRequest().getMethod()),
                        Optional.empty(),
                        Optional.empty(),Optional.empty()));
            }
        });

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");

        driver.findElement(By.cssSelector("button[routerlink*='library']")).click();

        Thread.sleep(3000);

        System.out.println(driver.findElement(By.cssSelector("p")).getText());


    }

}
