package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.DriverSetup;

import java.time.Duration;

public class HomePage {

    private WebDriver driver() {
        return DriverSetup.getDriver();
    }


    By searchBox = By.id("search-autocomplete-input");

    public boolean verifySearchBox() {
        return driver().findElement(searchBox).isDisplayed()
                && driver().findElement(searchBox).isEnabled();
    }
}
