package co.silverpath.didofood;

public class PagerModel {
    String img_url;
    String title;
    String sub_title;
    String rate;
    String star;


    public PagerModel() {
    }

    public PagerModel(String img_url, String title, String sub_title, String rate, String star) {
        this.img_url = img_url;
        this.title = title;
        this.sub_title = sub_title;
        this.rate = rate;
        this.star = star;
    }

    public String getImg_url() {
        return img_url;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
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

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getStar() {
        return star;
    }

    public void setStar(String star) {
        this.star = star;
    }
}
