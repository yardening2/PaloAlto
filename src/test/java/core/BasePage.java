package core;

import org.openqa.selenium.WebDriver;

public class BasePage {

    protected WebDriver driver;
    public String url;

    public BasePage(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
    }

    public void navigate() {
        driver.get(url);
    }

}
