package core;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class Actions {

    private static final int DEFAULT_WAIT_SECONDS = 5;

    public static void sendKeys(WebDriver driver, By selector, String keys) {
        waitForVisibility(driver, selector);
        driver.findElement(selector).sendKeys(keys);
    }

    public static void click(WebDriver driver, By selector) {
        waitForClickable(driver, selector);
        driver.findElement(selector).click();
    }

    public static void selectByVisibleText(WebDriver driver, By selector, String text) {
        waitForVisibility(driver, selector);
        Select select = new Select(driver.findElement(selector));
        select.selectByVisibleText(text);
    }

    public static List<String> getElementsText(WebDriver driver, By selector) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(selector))
                .stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    public static void waitForVisibility(WebDriver driver, By selector) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
        wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
    }

    public static void waitForClickable(WebDriver driver, By selector) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
        wait.until(ExpectedConditions.elementToBeClickable(selector));
    }

}
