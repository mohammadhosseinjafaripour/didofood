package co.silverpath.didofood.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.MimeTypeMap;

import androidx.core.content.ContextCompat;

import org.jetbrains.annotations.Nullable;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

/**
 * Created by android_sp on 6/20/2018.
 */

public class SpFileUtils {


     //متدی برای تبدیل عکس به string همراه با فشرده سازی
    public static String imageToStringWithCompressed(Context context, @Nullable Uri imageUri, @Nullable Bitmap bitmapp) {
        try {
            if(imageUri != null && bitmapp == null){

                Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), imageUri);
                ByteArrayOutputStream bao = new ByteArrayOutputStream();
                int nh = (int) (bitmap.getHeight() * (512.0 / bitmap.getWidth()));
                Bitmap scaled = Bitmap.createScaledBitmap(bitmap, 512, nh, true);
                scaled.compress(Bitmap.CompressFormat.JPEG, 100, bao);
                byte[] ba = bao.toByteArray();
                String imageString = Base64.encodeToString(ba, Base64.DEFAULT);
                return imageString;
            }else {
                ByteArrayOutputStream bao = new ByteArrayOutputStream();
                int nh = (int) (bitmapp.getHeight() * (512.0 / bitmapp.getWidth()));
                Bitmap scaled = Bitmap.createScaledBitmap(bitmapp, 512, nh, true);
                scaled.compress(Bitmap.CompressFormat.JPEG, 100, bao);
                byte[] ba = bao.toByteArray();
                String imageString = Base64.encodeToString(ba, Base64.DEFAULT);
                return imageString;
            }
        }catch (Exception e){
            return null;
        }
    }

    public static String getAbsolutePath(Uri uri , Activity activity) {
        String[] projection = { MediaStore.MediaColumns.DATA };
        @SuppressWarnings("deprecation")
        Cursor cursor = activity.managedQuery(uri, projection, null, null, null);
        if (cursor != null) {
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.MediaColumns.DATA);
            cursor.moveToFirst();
            return cursor.getString(column_index);
        } else
            return null;
    }

    public static Bitmap decodeFile(String path) {
        try {
            // Decode image size
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(path, o);
            // The new size we want to scale to
            final int REQUIRED_SIZE = 70;

            // Find the correct scale value. It should be the power of 2.
            int scale = 1;
            while (o.outWidth / scale / 2 >= REQUIRED_SIZE && o.outHeight / scale / 2 >= REQUIRED_SIZE)
                scale *= 2;

            // Decode with inSampleSize
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = scale;
            return BitmapFactory.decodeFile(path, o2);
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return null;

    }
    //متدی برای تبدیل عکس به string
    public static String imageToString(Context context,@Nullable Uri imageUri , @Nullable Bitmap bitmapp) {
        try {
            if(imageUri != null && bitmapp == null){
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), imageUri);
                ByteArrayOutputStream bao = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bao);
                byte[] ba = bao.toByteArray();
                String imageString = Base64.encodeToString(ba, Base64.DEFAULT);
                return imageString;
            }else{
                ByteArrayOutputStream bao = new ByteArrayOutputStream();
                bitmapp.compress(Bitmap.CompressFormat.JPEG, 100, bao);
                byte[] ba = bao.toByteArray();
                String imageString = Base64.encodeToString(ba, Base64.DEFAULT);
                return imageString;
            }

        }catch (Exception e){
            return null;
        }
    }

    public static Uri bitmapToUri(Context context , Bitmap inImage){
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            inImage.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
            String path = MediaStore.Images.Media.insertImage(context.getContentResolver(), inImage, "Title", null);
            return Uri.parse(path);

    }


    public static Bitmap imageUriToBitmap(Context context,Uri imageUri ) throws IOException {

        final BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap bitmap=BitmapFactory.decodeFile(imageUri.getPath(), options);
        if (bitmap!=null){
            return bitmap;
        }


        String path = imageUri.toString(); // "file:///mnt/sdcard/FileName.mp3"
        try {
            File file = new File(new URI(path));
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }

        Bitmap bitmap1=BitmapFactory.decodeFile(FilePath.getPath(context,imageUri));
        if (bitmap1!=null){
            return bitmap1;
        }
        Bitmap bitmap2 = BitmapFactory.decodeFile(SpFileUtils.getRealPathFromURI(context,imageUri));
        if (bitmap2!=null){
            return bitmap2;
        }
        Bitmap bitmap3 = MediaStore.Images.Media.getBitmap(context.getContentResolver(), imageUri);
        if (bitmap3!=null){
            return  bitmap3;
        }

        Bitmap bitmap4=BitmapFactory.decodeFile(getRealPathFromURI(context,imageUri));
        if (bitmap4!=null){
            return bitmap4;
        }


        return null;
    }


    //متدی جهت بدست آوردن مسیر پوشه مربوط به برنامه در گوشی کاربر
    public static String getRootDirPath(Context context) {
        if (Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState())) {
            File file = ContextCompat.getExternalFilesDirs(context.getApplicationContext(),
                    null)[0];
            return file.getAbsolutePath();
        } else {
            return context.getApplicationContext().getFilesDir().getAbsolutePath();
        }
    }


    //متدی برای بدست آوردن نام فایل و پسوند آن
    public static String getFileName_ext(Uri uri) {
        String UriFile=uri.toString();
        String filename = UriFile.substring(UriFile.lastIndexOf("/") + 1);
        return filename;
    }


    //متدی برای بدست آوردن نام فایل
    public static String getFileName(String fileUrl) {
        try {
            String filename = fileUrl.substring(fileUrl.lastIndexOf("/") + 1,fileUrl.lastIndexOf("."));
            return filename;
        }catch (Exception e){
            return null;
        }
    }


    public static String getMimeType(Context context, Uri uri) {
        String extension;

        //Check uri format to avoid null
        if (uri.getScheme().equals(ContentResolver.SCHEME_CONTENT)) {
            //If scheme is a content
            final MimeTypeMap mime = MimeTypeMap.getSingleton();
            extension = mime.getExtensionFromMimeType(context.getContentResolver().getType(uri));
        } else {
            //If scheme is a File
            //This will replace white spaces with %20 and also other special characters. This will avoid returning null values on file name with spaces and special characters.
            extension = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());

        }

        return extension;
    }


    //متدی برای بدست آوردن مسیر عکس انتخابی
    public static String getRealPathFromURI(Context context, Uri contentUri) {
        Cursor cursor = null;
        try {
            String[] proj = {MediaStore.Images.Media.DATA};
            cursor = context.getContentResolver().query(contentUri, proj, null, null, null);
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            return cursor.getString(column_index);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }


}
