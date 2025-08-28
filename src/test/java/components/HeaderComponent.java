package components;

import core.BaseComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;

public class HeaderComponent extends BaseComponent {

    public final SearchFieldComponent searchFieldComponent;
    public final By headerSearchContainer = By.cssSelector("header #search");
    public final By searchField;
    public final By searchButton;

    public HeaderComponent(WebDriver driver) {
        super(driver);
        searchFieldComponent =  new SearchFieldComponent(driver);
        searchField = new ByChained(headerSearchContainer, searchFieldComponent.searchField);
        searchButton = new ByChained(headerSearchContainer, searchFieldComponent.searchButton);
    }
}
