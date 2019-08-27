package co.silverpath.didofood;

public class ShopCartMiddleModel {
    String title;
    String sub_title;
    String price;
    String count;


    public ShopCartMiddleModel(String title, String sub_title, String price, String count) {
        this.title = title;
        this.sub_title = sub_title;
        this.price = price;
        this.count = count;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSub_title() {
        return sub_title;
    }

    public void setSub_title(String sub_title) {
        this.sub_title = sub_title;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }
}