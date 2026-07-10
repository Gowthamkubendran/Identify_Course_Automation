package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverSetup {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();



    public static void initializeDriver(String browser) {

        WebDriver webDriver;

        switch (browser.toLowerCase()) {

            case "edge":

                webDriver = new EdgeDriver();
                break;



            default:

                webDriver = new ChromeDriver();
        }

        driver.set(webDriver);

    }


    public static WebDriver getDriver() {
        return driver.get();
    }

}