package components;

import core.Actions;
import core.BaseComponent;
import data.Item;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ListItemsViewComponent extends BaseComponent {

    public final By itemThumbnail = By.cssSelector(".product-thumb");
    public final By itemTitle = By.cssSelector("h4");
    public final By itemDescription = By.cssSelector("p:not(.price)");
    public final By itemPrice = By.cssSelector(".price");
    public final By imageUrl = By.cssSelector("img");

    public ListItemsViewComponent(WebDriver driver) {
        super(driver);
    }

    public boolean isItemsSorted() {
        List<String> titles = Actions.getElementsText(driver, itemTitle);
        List<String> sortedTitles = new ArrayList<>(titles);
        sortedTitles.sort(String.CASE_INSENSITIVE_ORDER);
        return sortedTitles.equals(titles);
    }

    public List<Item> getItems() {
        List<Item> resultList = new ArrayList<>();
        List<WebElement> items = driver.findElements(itemThumbnail);
        for (WebElement item : items) {
            String title = item.findElement(itemTitle).getText();
            String description = item.findElement(itemDescription).getText();
            String imgUrl = item.findElement(imageUrl).getAttribute("src");
            String price = item.findElement(itemPrice).getText().split("\n")[0].replace("$","");
            resultList.add(new Item(title, description, imgUrl, Double.parseDouble(price)));
        }
        return resultList;
    }

}
