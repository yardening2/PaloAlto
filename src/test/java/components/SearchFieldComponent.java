package components;

import core.BaseComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchFieldComponent extends BaseComponent {

    public final By searchField = By.cssSelector("input[name=\"search\"]");
    public final By searchButton = By.cssSelector("button .fa-search");

    public SearchFieldComponent(WebDriver driver) {
        super(driver);
    }

}
