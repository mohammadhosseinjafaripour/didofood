package co.silverpath.didofood;

public class ReserveModel {

    String time;
    String dayofweek;

    public ReserveModel(String time, String dayofweek) {
        this.time = time;
        this.dayofweek = dayofweek;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDayofweek() {
        return dayofweek;
    }

    public void setDayofweek(String dayofweek) {
        this.dayofweek = dayofweek;
    }
}
