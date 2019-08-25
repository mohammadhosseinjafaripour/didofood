package co.silverpath.didofood;

public class RestaurantMainModel {

    String main_title;
    String main_icon;
    String title;
    String sub_title;
    String price;


    public RestaurantMainModel(String main_title, String main_icon, String title, String sub_title, String price) {
        this.main_title = main_title;
        this.main_icon = main_icon;
        this.title = title;
        this.sub_title = sub_title;
        this.price = price;
    }

    public String getMain_title() {
        return main_title;
    }

    public void setMain_title(String main_title) {
        this.main_title = main_title;
    }

    public String getMain_icon() {
        return main_icon;
    }

    public void setMain_icon(String main_icon) {
        this.main_icon = main_icon;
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
}
