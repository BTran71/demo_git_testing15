package driver;

import org.openqa.selenium.edge.EdgeDriver;

public class EgdeDriverManager extends DriverManager{
    @Override
    public void createWebDriver(){
        this.driver=new EdgeDriver();
    }
}
