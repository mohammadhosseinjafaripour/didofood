package co.silverpath.didofood.amir.model_fake;

public class FoodCategoryModel {
    private int image;
    private String title;

    public FoodCategoryModel(int image, String title) {
        this.image = image;
        this.title = title;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

}
