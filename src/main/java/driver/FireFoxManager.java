package driver;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxManager extends DriverManager{
    @Override
    public void createWebDriver() {
        this.driver=new FirefoxDriver();
    }
}
