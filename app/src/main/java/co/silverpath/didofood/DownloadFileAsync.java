package co.silverpath.didofood;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.widget.ProgressBar;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.UUID;

import co.silverpath.didofood.Database.DatabaseHelper;

/**
 * Created by jfp on 07/08/2019.
 */
public class DownloadFileAsync extends AsyncTask<String, String, String> {

    private static final String TAG = "DOWNLOADFILE";

    public static final int DIALOG_DOWNLOAD_PROGRESS = 0;
    private PostDownload callback;
    private Context context;
    private FileDescriptor fd;
    private File file;
    private String downloadLocation;
    private ProgressDialog progressBar;
    DatabaseHelper db;

    public DownloadFileAsync(String store_id, Context context, PostDownload callback) {
        progressBar = new ProgressDialog(context);
        progressBar.setMax(100);
        progressBar.setTitle("لطفا کمی صبر کنید...");
        progressBar.setProgress(0);
        this.context = context;
        this.callback = callback;
        db = new DatabaseHelper(context);
        File folder = new File(Environment.getExternalStorageDirectory().toString() + "/didofood/");
        if (!folder.exists())
            folder.mkdirs();
        UUID uuid = UUID.randomUUID();
        String folderPath = uuid.toString();
        File second_folder = new File(Environment.getExternalStorageDirectory().toString() + "/didofood/" + folderPath);
        second_folder.mkdirs();

        String extStorageDirectory = Environment.getExternalStorageDirectory().toString() + "/didofood/" + folderPath + "/content.zip";
        db.insertArFile(new ArModel("false", "false", folderPath, store_id));
        this.downloadLocation = extStorageDirectory;

    }

    @Override
    protected void onPreExecute() {
        progressBar.show();
        super.onPreExecute();
    }

    @Override
    protected String doInBackground(String... aurl) {
        int count;

        try {
            URL url = new URL(aurl[0]);
            URLConnection connection = url.openConnection();
            /*connection.setRequestProperty("Accept-Encoding", "identity");
            connection.setRequestProperty("Accept-Charset", "UTF-8");
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded" );*/
           /* connection.setConnectTimeout(30000);
            connection.setReadTimeout(30000);*/
            connection.connect();

            int lenghtOfFile = connection.getContentLength();
            Log.d(TAG, "Length of the file: " + lenghtOfFile);

            InputStream input = new BufferedInputStream(url.openStream());
            file = new File(downloadLocation);
            FileOutputStream output = new FileOutputStream(file);
            Log.d(TAG, "file saved at " + file.getAbsolutePath());
            fd = output.getFD();

            byte data[] = new byte[1024];
            long total = 0;
            while ((count = input.read(data)) != -1) {
                total += count;
                publishProgress("" + (int) ((total * 100) / lenghtOfFile));
                output.write(data, 0, count);
            }

            output.flush();
            output.close();
            input.close();
        } catch (Exception e) {
            Log.e("bug",e.toString());
        }
        return null;

    }

    protected void onProgressUpdate(String... progress) {
        Log.d(TAG, progress[0]);
        Handler handler = new Handler();
        handler.post(new Runnable() {
            @Override
            public void run() {
                progressBar.setProgress(Integer.parseInt(progress[0]));

            }
        });
    }

    @Override
    protected void onPostExecute(String unused) {
        progressBar.dismiss();
        if (callback != null) callback.downloadDone(file);
    }

    public static interface PostDownload {
        void downloadDone(File fd);
    }
}