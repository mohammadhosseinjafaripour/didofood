package co.silverpath.didofood;

public class OpinionModel {
    String name;
    String rating;
    String time;
    String opinion;

    public OpinionModel(String name, String rating, String time, String opinion) {
        this.name = name;
        this.rating = rating;
        this.time = time;
        this.opinion = opinion;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getOpinion() {
        return opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }
}
