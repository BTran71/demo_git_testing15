package driver;

import org.openqa.selenium.WebDriver;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverThreadLocal =new ThreadLocal<>();

//    Phương thức để thiết lập WebDriver cho Thread hiện tại
    public static void setDriverThreadLocal(WebDriver driver){
        driverThreadLocal.set(driver);
    }
//    Lấy webdriver của Thread hiện tại
    public static WebDriver getDriver(){
        return driverThreadLocal.get();
    }

//    Xóa Driver của Thread hiện tại
    public static void removeDriver(){
        driverThreadLocal.remove();
    }
}
