package co.silverpath.didofood;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.util.Log;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;

public class DownloadFileFromURL extends AsyncTask<String, String, String> {

    String url;
    String type;
    private PostDownload callback;
    String fileName;
    String mpath = "";

    public DownloadFileFromURL(Context context, String url, String type, PostDownload callback) {
        this.url = url;
        this.type = type;
        this.callback = callback;


    }


    public DownloadFileFromURL() {

    }

    public void Execute() {
        new DownloadFileFromURL().execute(url);
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();


    }

    @Override
    protected String doInBackground(String... f_url) {
        int count;
        try {
            File folder = new File(Environment.getExternalStorageDirectory() + "/didofood");
            boolean success = true;
            if (!folder.exists()) {
                success = folder.mkdir();
            }

            URL url = new URL(f_url[0]);
            URLConnection conection = url.openConnection();
            conection.connect();
            int lenghtOfFile = conection.getContentLength();

            InputStream input = new BufferedInputStream(url.openStream(), 8192);


            String[] split = f_url[0].split("/");

            fileName = split[split.length-1].replace("?cat=db","");

            mpath = Environment.getExternalStorageDirectory().toString() + "/didofood/" + fileName + "." + type;
            OutputStream output = new FileOutputStream(mpath);

            byte data[] = new byte[1024];

            long total = 0;

            while ((count = input.read(data)) != -1) {
                total += count;
                // publishing the progress....
                // After this onProgressUpdate will be called
                publishProgress("" + (int) ((total * 100) / lenghtOfFile));

                // writing data to file
                output.write(data, 0, count);
            }

            // flushing output
            output.flush();

            // closing streams
            output.close();
            input.close();

        } catch (Exception e) {
            Log.e("Error: ", e.getMessage());
        }

        return null;
    }

    protected void onProgressUpdate(String... progress) {
    }

    @Override
    protected void onPostExecute(String file_url) {
        if (callback != null) callback.downloadDone(mpath);

    }

    public static interface PostDownload {
        void downloadDone(String fd);
    }


}