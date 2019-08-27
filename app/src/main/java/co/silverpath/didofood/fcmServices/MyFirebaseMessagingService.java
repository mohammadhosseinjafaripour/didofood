package co.silverpath.didofood.fcmServices;


import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;

import androidx.core.app.NotificationCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import co.silverpath.didofood.MainActivity;
import co.silverpath.didofood.R;

/**
 * Created by SilverPath3 on 11/25/2017.
 */

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    String status , title , body , id;
    PendingIntent pendingIntent;

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {

        //GET DATA MESSAGE
        if (remoteMessage.getData().size() > 0){
            title = remoteMessage.getData().get("title");
            body = remoteMessage.getData().get("body");
        }


        if (remoteMessage.getNotification() != null){
            title = remoteMessage.getNotification().getTitle();
            body = remoteMessage.getNotification().getBody();
        }


        status = remoteMessage.getData().get("reservation_status");
        id = remoteMessage.getData().get("reservation_id");


        showNotification();

    }

    private void showNotification() {

        Intent i0 = new Intent(this , MainActivity.class);
        i0.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        pendingIntent = PendingIntent.getActivity(this , 55 , i0 , PendingIntent.FLAG_ONE_SHOT);

        //SET SOUND
        Uri notificationSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        if (title == null) {
            title = "پلارت";
        }

        if (body == null) {
            body = "پلارت";
        }

        NotificationCompat.Builder notifiBuilder = new NotificationCompat.Builder(this)
              //  .setSmallIcon(R.drawable.pelato_dark)
                .setContentTitle(title)
                .setContentText(body)
                .setAutoCancel(true)
                .setSound(notificationSound)
                .setContentIntent(pendingIntent);

        NotificationManager nManager = (NotificationManager)getSystemService(Context.NOTIFICATION_SERVICE);
        nManager.notify(55 , notifiBuilder.build());
    }
}
