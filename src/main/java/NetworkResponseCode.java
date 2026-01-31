import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v114.network.Network;
import org.openqa.selenium.devtools.v114.network.model.Request;
import org.openqa.selenium.devtools.v114.network.model.Response;

import java.util.Optional;

public class NetworkResponseCode {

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

        devTools.addListener(Network.requestWillBeSent(),request->{
            Request req = request.getRequest();
            System.out.println(req.getUrl());
            req.getHeaders();
        });

        //Event will get fired
        devTools.addListener(Network.responseReceived(),responseReceived -> {

            Response response = responseReceived.getResponse();
            System.out.println(response.getUrl());
            // responseReceived.getResponse().getStatus();
            System.out.println(response.getStatus());

            if(response.getStatus().toString().startsWith("4"))
            {
                System.out.println(response.getUrl()+"is failing with status code"+response.getStatus());
            }

        });

        driver.get("https://rahulshettyacademy.com/angularAppdemo");

        driver.findElement(By.cssSelector("button[routerlink*='library']")).click();



    }
}
