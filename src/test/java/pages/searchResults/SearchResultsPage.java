package pages.searchResults;

import components.ListItemsViewComponent;
import components.ResultsViewSelectorComponent;
import components.SortResultsComponent;
import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage extends BasePage {

    public final By pageContainer;
    public final SortResultsComponent sortResultsComponent;
    public final ResultsViewSelectorComponent resultsViewSelectorComponent;
    public final ListItemsViewComponent listItemsViewComponent;

    public SearchResultsPage(WebDriver driver, String url) {
        super(driver, url + "/index.php?route=product/search&search=");
        pageContainer = By.cssSelector("#product-search");
        sortResultsComponent = new SortResultsComponent(driver, pageContainer);
        resultsViewSelectorComponent = new ResultsViewSelectorComponent(driver, pageContainer);
        listItemsViewComponent = new ListItemsViewComponent(driver);
    }

}
