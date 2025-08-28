package pages;

import components.HeaderComponent;
import core.BasePage;
import org.openqa.selenium.WebDriver;
import pages.searchResults.SearchResultsPage;

public class TutorialsNinjaPage extends BasePage {

    public final SearchResultsPage searchResultsPage;
    public final HeaderComponent headerComponent;

    public TutorialsNinjaPage(WebDriver driver, String url) {
        super(driver, url);
        searchResultsPage = new SearchResultsPage(driver, url);
        headerComponent = new HeaderComponent(driver);
    }

}
