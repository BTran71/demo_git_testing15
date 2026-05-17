package Base;

import Report.ExtentReportManager;
import driver.ChromeDriverManager;
import driver.DriverFactory;
import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

public class BaseTest{
//    khai báo logger để sử dụng trong các class kế thừa BaseTest
    protected final Logger LOG= LogManager.getLogger(getClass());

    @BeforeSuite
    public void BeforeSuite(){
        LOG.info("Starting before suite - initialize extent report");
//        Khởi tạo extent report khi chạy bất kỳ testcase
        ExtentReportManager.initializeExtentReports();
    }

    @BeforeClass
    public void BeforeClass(){
        LOG.info("Starting before class - initialize webdriver");
        DriverManager driverManager=new ChromeDriverManager();
        driverManager.createWebDriver();

        WebDriver driver=driverManager.getDriver();
        DriverFactory.setDriverThreadLocal(driver);
    }

    @BeforeMethod
//    Lưu ý phải khởi tạo report trong before suite trc khi gọi createTest này
    public void BeforeMethod(Method method){
        LOG.info("Starting before method - create test in extent report"+method.getName());

//        Khởi tạo testcase trong extent report
//        getName trả về teencuar method đang đc gọi vd test_valid_register
        ExtentReportManager.createTest(method.getName());
    }

    @AfterMethod
    public void AfterMethod(ITestResult testResult){
        LOG.info("Starting after method - check test result and capture screenshot if fail "+testResult.getMethod().getMethodName());
//        Kiểm tra testcase có status là fail thì thực hiện capture và ghi lỗi
        if (testResult.getStatus()==ITestResult.FAILURE){
//            capture màn hình khi testcase fail
            ExtentReportManager.captureScreenshot(DriverFactory.getDriver(),testResult.getMethod().getMethodName());
//            Ghi loi vao extent report
            ExtentReportManager.fail(testResult.getThrowable().toString());
        }
    }

    @AfterClass
    public void AfterClass(){
        LOG.info("Starting after class - quit driver");

        WebDriver driver=DriverFactory.getDriver();
        if (driver!=null){
            driver.quit();
        }
        DriverFactory.removeDriver();
    }

    @AfterSuite
    public void AfterSuite(){
        LOG.info("Starting after suite - flush extent report");

//        Dùng để kết thúc và ghi nhận kết quả report sau khi chạy hết các testcase
        ExtentReportManager.flushReports();

        LOG.info("-------------------------Suite Finish--------------------------");
    }
}
