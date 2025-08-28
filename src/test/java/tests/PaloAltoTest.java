package tests;

import components.SortResultsComponent;
import core.Actions;
import core.BaseTest;
import data.Item;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;

import static data.Item.byPrice;

public class PaloAltoTest extends BaseTest {

    @Test
    public void testSortAlphabeticallyAscending() {
        getTutorialsNinjaPage().navigate();
        Actions.sendKeys(getDriver(), getTutorialsNinjaPage().headerComponent.searchField, "iPod");
        Actions.click(getDriver(), getTutorialsNinjaPage().headerComponent.searchButton);
        Actions.click(getDriver(), getTutorialsNinjaPage().searchResultsPage.resultsViewSelectorComponent.listView);
        Actions.selectByVisibleText(
                getDriver(),
                getTutorialsNinjaPage().searchResultsPage.sortResultsComponent.searchResultsDropdown,
                SortResultsComponent.Options.NameAZ.value);
        Assert.assertTrue(getTutorialsNinjaPage().searchResultsPage.listItemsViewComponent.isItemsSorted());
    }

    @Test
    public void ipodStorage() {
        getTutorialsNinjaPage().navigate();
        Actions.sendKeys(getDriver(), getTutorialsNinjaPage().headerComponent.searchField, "iPod");
        Actions.click(getDriver(), getTutorialsNinjaPage().headerComponent.searchButton);
        Actions.click(getDriver(), getTutorialsNinjaPage().searchResultsPage.resultsViewSelectorComponent.listView);
        List<Item> items = getTutorialsNinjaPage().searchResultsPage.listItemsViewComponent.getItems();
        Item maxItem = Collections.max(items, byPrice);
        System.out.println("Max item:\n"
                + maxItem.title + "\n"
                + maxItem.description + "\n"
                + maxItem.imageUrl + "\n"
                + maxItem.price + "\n");
        Item minItem = Collections.min(items, byPrice);
        System.out.println("Max item:\n"
                + minItem.title + "\n"
                + minItem.description + "\n"
                + minItem.imageUrl + "\n"
                + minItem.price + "\n");
    }

}
