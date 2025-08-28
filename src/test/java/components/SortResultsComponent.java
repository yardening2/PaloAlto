package components;

import core.BaseComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;

public class SortResultsComponent extends BaseComponent {

    public final By searchResultsDropdown;

    public SortResultsComponent(WebDriver driver, By parentSelector) {
        super(driver);
        searchResultsDropdown = new ByChained(parentSelector, By.cssSelector("#input-sort"));
    }

    public enum Options {
        NameAZ("Name (A - Z)"),
        NameZA("Name (Z - A)");

        public final String value;

        Options(String value) {
            this.value = value;
        }
    }

}
