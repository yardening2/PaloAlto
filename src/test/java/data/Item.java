package data;

import java.util.Comparator;

public class Item {
    public String title;
    public String description;
    public Double price;
    public String imageUrl;

    public static Comparator<Item> byPrice = Comparator.comparingDouble(i -> i.price);

    public Item(String title, String description, String imageUrl, Double price) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.price = price;
    }
}
