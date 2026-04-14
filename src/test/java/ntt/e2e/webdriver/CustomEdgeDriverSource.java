package ntt.e2e.webdriver;

import net.thucydides.core.webdriver.DriverSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class CustomEdgeDriverSource implements DriverSource {

    @Override
    public WebDriver newDriver() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1440,900");
        options.addArguments("--disable-gpu");
        return new EdgeDriver(options);
    }

    @Override
    public boolean takesScreenshots() {
        return true;
    }

    @Override
    public Class<? extends WebDriver> driverType() {
        return EdgeDriver.class;
    }
}
