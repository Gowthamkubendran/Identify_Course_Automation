package utilities;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverSetup {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();



    public static void initializeDriver(String browser,String runType) throws MalformedURLException {

        WebDriver webdriver = null;
        switch(runType.toLowerCase()) {

            case "local":

                switch(browser.toLowerCase()) {

                    case "chrome":



                        webdriver=new ChromeDriver();
                        break;

                    case "edge":



                        webdriver=new EdgeDriver();
                        break;

                    default:


                        System.out.println("chrome and edge browser are only supported");
                      //  Assert.fail("Invalid Browser");
                        break;
                }

                break;

            case "remote":

                URL huburl = new URL("http://localhost:4444/wd/hub");
                DesiredCapabilities cap = new DesiredCapabilities();
                //cap.setPlatform(Platform.WIN11); //cap.setPlatform(Platform.MAC);

                switch(browser.toLowerCase()) {

                    case "chrome":



                        cap.setBrowserName("chrome");
                        break;

                    case "edge":



                        cap.setBrowserName("MicrosoftEdge");
                        break;

                    default:


                        System.out.println("chrome and edge browser are only supported");
                      //  Assert.fail("Invalid Browser");
                        break;
                }

                webdriver = new RemoteWebDriver(huburl, cap);

                break;

            default:


                System.out.println("Wrong run type of the project");
                //Assert.fail("Invalid Project run type");
                break;
        }

        driver.set(webdriver);

    }


    public static WebDriver getDriver() {
        return driver.get();
    }

}