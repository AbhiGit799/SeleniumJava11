import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import java.net.URI;
import java.util.function.Predicate;

public class BasicAuthDemo {

    public static void main(String[] args) {
        ChromeOptions options1 = new ChromeOptions();
        //Opening Chrome in Private Window
        options1.addArguments("--incognito");
        System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");

        //For DEV Tools we are using ChromeDriver
        ChromeDriver driver = new ChromeDriver(options1);

        Predicate<URI> uriPredicate = uri -> uri.getHost().contains("httpbin.org");

        ((HasAuthentication) driver).register(uriPredicate, UsernameAndPassword.of("foo", "bar"));

        driver.get("https://httpbin.org/basic-auth/foo/bar");

    }

}
