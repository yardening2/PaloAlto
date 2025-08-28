package components;

import core.BaseComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.pagefactory.ByChained;

public class ResultsViewSelectorComponent extends BaseComponent {

    public final By listView;
    public final By gridView;

    public ResultsViewSelectorComponent(WebDriver driver, By parentSelector) {
        super(driver);
        listView = new ByChained(parentSelector, By.cssSelector("#list-view"));
        gridView = new ByChained(parentSelector, By.cssSelector("#grid-view"));
    }

}
