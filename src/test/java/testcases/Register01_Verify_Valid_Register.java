package testcases;

import Base.BasePage;
import Base.BaseTest;
import Report.ExtentReportManager;
import driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CommonDialog;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;
import pages.component.TopBarNavigation;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.UUID;

public class Register01_Verify_Valid_Register extends BaseTest {
    @Test
    public void test_valid_register(){
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        ExtentReportManager.info("Bước 1: Truy cập mở trình duyệt truy cập vào trang Demo1");
        LOG.info("Bước 1: Truy cập mở trình duyệt truy cập vào trang Demo1");
        driver.get("https://demo1.cybersoft.edu.vn/");
//        ChromeOptions options=new ChromeOptions();
//        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});//Tắt automation bar
//        options.setExperimentalOption("useAutomationExtension", false);//Tắt automation bar
//

//
//        WebDriver chromeDriver=new ChromeDriver(options);
//        chromeDriver.manage().window().maximize(); // maximize windows
//        chromeDriver.get("https://demo1.cybersoft.edu.vn/");

//        Khai báo webdriverwait
//        WebDriverWait wait=new WebDriverWait(chromeDriver, Duration.ofSeconds(30));

//        FluentWait
        FluentWait<WebDriver> wait=new FluentWait<>(driver);
        wait.withTimeout(Duration.ofSeconds(30));//set timeout chờ
        wait.pollingEvery(Duration.ofSeconds(1)); //sau bao lâu kt lại
        wait.ignoring(NoSuchElementException.class); //Khai báo exception bỏ qua


//        Khai bao page Object
        HomePage homePage=new HomePage(driver);
        RegisterPage registerPage=new RegisterPage(driver);
        LoginPage loginPage=new LoginPage(driver);



        //Pre-condition: User is on register page
//        Click on 'Dang ky' link on the top right
        ExtentReportManager.info("Bước 2: click vào link đăng ký trên thanh điều hướng");
        LOG.info("Bước 2: click vào link đăng ký trên thanh điều hướng");
        homePage.getTopBarNavigation().navigateToRegisterPage();
        ExtentReportManager.info("Bước 3: Nhập thông tin hợp lệ vào form đăng ký");
        LOG.info("Bước 3: Nhập thông tin hợp lệ vào form đăng ký");

//        Step 1: Enter account
        String accountName= UUID.randomUUID().toString();
        String email=accountName+"@example.com";

        System.out.println(accountName);
        System.out.println(email);
        ExtentReportManager.info("Buớc 4: nhập thông tin hợp lệ vào ô tài khoản");
        LOG.info("Buớc 4: nhập thông tin hợp lệ vào ô tài khoản");
        registerPage.enterAccount(accountName);

        ExtentReportManager.info("Bước 5: Nhập thng tin hợp lệ cho ô mật khẩu");
        LOG.info("Bước 5: Nhập thng tin hợp lệ cho ô mật khẩu");
//        Step 2: Enter password
        String password="123456";
       registerPage.enterPassword(password);

        ExtentReportManager.info("Bước 6: nhập thông tin hợp lệ vào ô nhâ lại mật khẩu");
        LOG.info("Bước 6: nhập thông tin hợp lệ vào ô nhâ lại mật khẩu");

//        Step 3: Re-enter password
        registerPage.reEnterPassword(password);

        ExtentReportManager.info("Bước 7: NHập thông tin hợp lệ vào ô fullname");
        LOG.info("Bước 7: NHập thông tin hợp lệ vào ô fullname");
//        Step 4: Enter fullname
        registerPage.enterFullName("testing");


        ExtentReportManager.info("Bước 8: Nhập thông tin hợp lệ vào ô email");
        LOG.info("Bước 8: Nhập thông tin hợp lệ vào ô email");
//        Step 5: Enter Email
       registerPage.enterEmail(email);

       ExtentReportManager.info("Bước 9: Nhấn nút đăng ký");
       LOG.info("Bước 9: Nhấn nút đăng ký");
//        Step 6: Click register
       registerPage.clickRegister();


       ExtentReportManager.info("Bước 10: Kiểm tra message đăng ký thành công");
       LOG.info("Bước 10: Kiểm tra message đăng ký thành công");
//        Step 7: Verify valid regiter successfully
//        VP1 (Verify Point 1): Đăng ký thành công 'message display'
//        By byLblRegisterMsg=By.id("swal2-title");
//        WebElement lblRegisterMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(byLblRegisterMsg));
//        String recordedRegisterMsg=lblRegisterMsg.getText();
        CommonDialog commonDialog=new CommonDialog(driver);
        String recordedRegisterMsg=commonDialog.getMsg();
        Assert.assertEquals(recordedRegisterMsg,"Đăng ký thành công","Register text message failed !");

        ExtentReportManager.info("Bước 11: Đợi thông báo đăng ký thành công đóng");
        LOG.info("Bước 11: Đợi thông báo đăng ký thành công đóng");
//        Wait message dialog dissapear
        commonDialog.waitForDialogBtnDisappear();
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(byLblRegisterMsg));

        ExtentReportManager.info("Bước 12: Nhấn vào link đăng nhập");
        LOG.info("Bước 12: Nhấn vào link đăng nhập");
        //VP2: Login successfully with registerged account
//        Click "Dang nhap" link
        homePage.getTopBarNavigation().navigateToLoginPage();

        ExtentReportManager.info("Bước 13: Nhập thông tin tài khoản");
        LOG.info("Bước 13: Nhập thông tin tài khoản");
//      Enter account to login
        loginPage.enterAccount(accountName);

        ExtentReportManager.info("Bước 14: Nhập thông tin mật khẩu");
        LOG.info("Bước 14: Nhập thông tin mật khẩu");
//        Enter password to login
        loginPage.enterPassword(password);

        ExtentReportManager.info("Bước 15: Nhấn nút đăng nhập");
        LOG.info("Bước 15: Nhấn nút đăng nhập");
//        Click Dang nhap button
        loginPage.clickLogin();

        ExtentReportManager.info("Bước 16: Kiểm tra message đăng nhập thành công và chuyển sang trang đăng nhập");
        LOG.info("Bước 16: Kiểm tra message đăng nhập thành công và chuyển sang trang đăng nhập");
//        VP:"Đăng nhập thành công" message display
        By byLblLoginMsg=By.id("swal2-title");
        WebElement lblLoginMsg=wait.until(ExpectedConditions.visibilityOfElementLocated(byLblLoginMsg));
        String recordedLoginMsg=lblLoginMsg.getText();
//        String recordedLoginMsg=commonDialog.getMsg();
        Assert.assertEquals(recordedLoginMsg,"Đăng nhập thành công","Register text message failed !");

//        chromeDriver.quit(); //Close broser and Quit chromedriver.exe
    }
}
