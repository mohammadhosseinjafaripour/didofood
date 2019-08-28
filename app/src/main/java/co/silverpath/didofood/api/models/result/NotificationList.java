package co.silverpath.didofood.api.models.result;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class NotificationList {

    @SerializedName("count_all")
    @Expose
    private Integer countAll;
    @SerializedName("notification_list")
    @Expose
    private List<NotificationList_> notificationList = null;

    public Integer getCountAll() {
        return countAll;
    }

    public void setCountAll(Integer countAll) {
        this.countAll = countAll;
    }

    public List<NotificationList_> getNotificationList() {
        return notificationList;
    }

    public void setNotificationList(List<NotificationList_> notificationList) {
        this.notificationList = notificationList;
    }

}