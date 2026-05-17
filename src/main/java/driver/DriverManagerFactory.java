package driver;

public class DriverManagerFactory {
    public static DriverManager getDriverManager(String browser){
        if (browser.equalsIgnoreCase("chrome"))
            return new ChromeDriverManager();
        else if (browser.equalsIgnoreCase("firefox")) {
            return new FireFoxManager();
        }
        else if (browser.equalsIgnoreCase("egde")) {
            return new EgdeDriverManager();
        }
        else
            throw new IllegalArgumentException("Browser not support: "+browser);
    }
}
