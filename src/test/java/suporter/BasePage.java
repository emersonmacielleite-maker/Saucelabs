package suporter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class BasePage {

    public WebDriver driver;

    protected void createChrome(){

        ChromeOptions browserOptions = new ChromeOptions();
        browserOptions.setPlatformName("Windows 11");
        browserOptions.setBrowserVersion("latest");
        Map<String, Object> sauceOptions = new HashMap<>();
        sauceOptions.put("username", "oauth-emersonmacielleite-0ac28");
        sauceOptions.put("accessKey", "0024fc37-eb3b-4e2d-9abb-97246888d193");
        sauceOptions.put("seleniumVersion", "4.38.0");
        sauceOptions.put("screenResolution", "1920x1080");
        sauceOptions.put("name", "testeInicial");
        browserOptions.setCapability("sauce:options", sauceOptions);

        // start the session
        URL url;
        try {
            url = new URL("https://ondemand.us-west-1.saucelabs.com:443/wd/hub");
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

        this.driver = new RemoteWebDriver(url, browserOptions);

    }



}
