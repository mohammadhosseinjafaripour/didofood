package co.silverpath.didofood;

public class ShopCartModel {
    String title;
    String date;
    String time;
    String count;


    public ShopCartModel(String title, String date, String time, String count) {
        this.title = title;
        this.date = date;
        this.time = time;
        this.count = count;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getCount() {
        return count;
    }

    public void setCount(String count) {
        this.count = count;
    }
}
