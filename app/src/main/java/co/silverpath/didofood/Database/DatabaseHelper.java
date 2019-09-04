package co.silverpath.didofood.Database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import co.silverpath.didofood.ArModel;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final int DB_VERSION = 1;
    private static final String DB_NAME = "db";
    private static final String TABLE_AR = "tbl_ar";
    private static final String TABLE_CART = "tbl_cart";
    private static final String KEY_ID = "id";
    private static final String KEY_AR_DOWNLOAD_STATUS = "ar_download_status";
    private static final String KEY_AR_EXIST = "ar_exist";
    private static final String KEY_STORE_ID = "store_id";
    private static final String KEY_AR_GUID = "ar_guid";// the name of each folder for ar files
    private static final String KEY_CART_TITLE = "cart_title";
    private static final String KEY_CART_SUBTITLE = "cart_sub_title";
    //private static final String KEY_CART_SUBTITLE = "cart_sub_title";


    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_AR + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_AR_DOWNLOAD_STATUS + " TEXT,"
                + KEY_AR_EXIST + " TEXT,"
                + KEY_STORE_ID + " TEXT,"
                + KEY_AR_GUID + " TEXT" + ")";


        db.execSQL(CREATE_TABLE);
    }

    public void insertArFile(ArModel arModel) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_STORE_ID, arModel.getStore_id());
        values.put(KEY_AR_DOWNLOAD_STATUS, arModel.getDownload_Status());
        values.put(KEY_AR_EXIST, arModel.getAr_exist());
        values.put(KEY_AR_GUID, arModel.getAr_guid());
        db.insert(TABLE_AR, null, values);
    }

    public String arExist(String store_id) {
        // if return empty it means ar file not exist in sdcard
        String result = "";
        SQLiteDatabase db = getReadableDatabase();
        String query = "select * from " + TABLE_AR + " where " + KEY_STORE_ID + " = " + store_id + " and " + KEY_AR_DOWNLOAD_STATUS + " = 'true' ";
        Cursor cursor = db.rawQuery(query, null);
        while (cursor.moveToNext()) {
            result = cursor.getString(3);
        }
        cursor.close();
        db.close();
        return result;
    }

    public void updateArValue(String key, String value, String store_id) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(key, value);
        db.update(TABLE_AR, values, " store_id = " + store_id, null);
    }

    public ArModel getUuid(String store_id) {
        ArModel result = new ArModel();
        SQLiteDatabase db = getReadableDatabase();
        String query = "select * from " + TABLE_AR + " where " + KEY_STORE_ID + " = " + store_id + " and " + KEY_AR_DOWNLOAD_STATUS + " = 'true' and " + KEY_AR_EXIST + " = 'true' ";
        Cursor cursor = db.rawQuery(query, null);
        while (cursor.moveToNext()) {
            result = new ArModel(
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(4),
                    cursor.getString(3)
            );
        }
        cursor.close();
        db.close();
        return result;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AR);
        onCreate(db);
    }
}