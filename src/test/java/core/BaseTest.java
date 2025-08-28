package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.TutorialsNinjaPage;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<TutorialsNinjaPage> tutorialsNinjaPageThreadLocal = new ThreadLocal<>();;

    @BeforeMethod
    public void setup() {
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(chromeOptions);
        driverThreadLocal.set(driver);
        tutorialsNinjaPageThreadLocal.set(new TutorialsNinjaPage(getDriver(), System.getenv("BASE_URL")));
    }

    @AfterMethod
    public void teardown() {
        WebDriver driver = getDriver();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driverThreadLocal.remove();
            }
        }
    }

    public WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public TutorialsNinjaPage getTutorialsNinjaPage() {
        return tutorialsNinjaPageThreadLocal.get();
    }
}