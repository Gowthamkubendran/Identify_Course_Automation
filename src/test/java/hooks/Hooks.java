package hooks;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.testng.Reporter;


import utilities.DriverSetup;



public class Hooks extends DriverSetup{


    @Before
    public void setup() throws MalformedURLException {

        String browser = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        String runType = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("runType");

        DriverSetup.initializeDriver(browser,runType);
    }


    @After
    public void tearDown(Scenario snr) throws IOException {

            if (snr.isFailed()) {
                // Take screenshot
                final byte[] screenshot = ((TakesScreenshot) DriverSetup.getDriver()).getScreenshotAs(OutputType.BYTES);
                // Attach to the report
                snr.attach(screenshot, "image/png", "Screenshot of failure");
            }

    	DriverSetup.getDriver().quit();
    }

}
