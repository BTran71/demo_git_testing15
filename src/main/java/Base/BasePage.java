package Base;

import Constants.TimeOutConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected final Logger LOG= LogManager.getLogger(getClass());
    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

//    Tái sử dụng wait
    public WebElement waitForElementVisible(By locator,long timeOutInSec){
        LOG.info("Waiting for element visible with locator: "+locator.toString()+" and timeout: "+timeOutInSec+" seconds");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element;
    }

    public void inputText(By locator, String text,long timeOutInSec){
        LOG.info("Inputting text: "+text+"infor element with locator: "+locator.toString()+" and timeout: "+timeOutInSec+" seconds");
//        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
//        WebElement txt=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        WebElement txt=waitForElementVisible(locator,timeOutInSec);
        txt.sendKeys(text);
    }
    public void inputText(By locator,String text){
        inputText(locator,text, TimeOutConstants.TIME_OUT_DEFAULT);
    }

    public void clickButton(By locator,long timeOutInSec){
        LOG.info("Click on element with locator: "+locator.toString()+" and timeout: "+timeOutInSec+" seconds");

//        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
//        WebElement btn=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        WebElement btn=waitForElementVisible(locator,timeOutInSec);
        btn.click();
    }
    public void click(By locator){
        clickButton(locator,TimeOutConstants.TIME_OUT_DEFAULT);
    }

    public String getText(By locator,long timeOutInSec){
        LOG.info("Getting text from element with locator: "+locator.toString()+" and timeout: "+timeOutInSec+" seconds");
        WebElement element=waitForElementVisible(locator,timeOutInSec);
        return element.getText();
    }
    public String getText(By locator){
        return getText(locator,TimeOutConstants.TIME_OUT_DEFAULT);
    }
}
