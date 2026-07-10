package pageobjects;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.DriverSetup;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class EnterprisePage {

    private WebDriver driver() {
        return DriverSetup.getDriver();
    }


    private WebDriverWait wait1() {
        return new WebDriverWait(driver(), Duration.ofSeconds(20));
    }
    private JavascriptExecutor js() {
        return (JavascriptExecutor) driver();
    }

    public   By forEnterprise =
            By.xpath("//a[text()='For Enterprise']");

    public   By formSection =
            By.xpath("//div[contains(@class,'BlockLayout-imageGrid')]");

    public  By firstName =
            By.id("FirstName");

    public  By lastName =
            By.id("LastName");

   public By email =
            By.id("Email");

   public By phone =
            By.id("Phone");

    public By organization =
            By.id("rentalField9");

    public By title =
            By.id("Title");

    public By company =
            By.id("Company");

   public By companySize =
            By.id("Employee_Range__c");

   public By describe =
            By.id("Self_Reported_Needs__c");

    public By country =
            By.id("Country");

   public By stateSelection =
            By.id("State");

   public By btn =
            By.cssSelector(".mktoButton");

    public By errorMsg =
            By.id("ValidMsgEmail");

    public void navigateToEnterprise() {

        WebElement enterprise =
                wait1().until(
                        ExpectedConditions.elementToBeClickable(
                                forEnterprise));

        js().executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                enterprise);

        js().executeScript("arguments[0].click();",enterprise);
    }

    public String getEnterprisePageTitle() {
        return driver().getTitle();
    }

    public void navigateTOForm() {

        WebElement form =
                wait1().until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        formSection));

        js().executeScript(
                "arguments[0].scrollIntoView(true);",
                form);
    }

    public boolean verifyForm() {

        WebElement form =
                wait1().until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        formSection));

        js().executeScript(
                "arguments[0].scrollIntoView(true);",
                form);

        return form.isDisplayed();
    }

    public void enterFormDetails(
            String fName,
            String lName,
            String mail,
            String ph,
            String org,
            String jobTitle,
            String companyName,
            String companyNo,
            String desc,
            String nation,
            String state) {

        wait1().until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(fName);

        driver().findElement(lastName).sendKeys(lName);
        driver().findElement(email).sendKeys(mail);
        driver().findElement(phone).sendKeys(ph);

        new Select(driver().findElement(organization))
                .selectByVisibleText(org);

        driver().findElement(title).sendKeys(jobTitle);

        driver().findElement(company).sendKeys(companyName);

        new Select(driver().findElement(companySize))
                .selectByVisibleText(companyNo);

        new Select(driver().findElement(describe))
                .selectByVisibleText(desc);

        new Select(driver().findElement(country))
                .selectByVisibleText(nation);

        new Select(driver().findElement(stateSelection))
                .selectByVisibleText(state);
    }

    public void submitForm() {

       WebElement submitBtn= wait1().until(
                        ExpectedConditions.elementToBeClickable(btn));
       js().executeScript("arguments[0].click();",submitBtn);
    }

    public String captureErrorMsg() throws IOException {

        WebElement err =
                wait1().until(
                        ExpectedConditions
                                .visibilityOfElementLocated(
                                        errorMsg));

        File screenshot =
                ((TakesScreenshot) driver())
                        .getScreenshotAs(OutputType.FILE);

        FileUtils.copyFile(
                screenshot,
                new File("screenshot/Error_Screenshot.png"));

        return err.getText();
    }
}