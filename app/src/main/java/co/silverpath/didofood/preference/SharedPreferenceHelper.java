package co.silverpath.didofood.preference;



import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import java.util.Set;

import co.silverpath.didofood.App;


public class SharedPreferenceHelper {

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    public SharedPreferenceHelper() {
        prefs = PreferenceManager.getDefaultSharedPreferences(App.getAppContext());
    }

    public void setString(String key, String value){
        editor = prefs.edit();
        editor.putString(key,value);
        editor.apply();
    }

    public void setInteger(String key, int value){
        editor = prefs.edit();
        editor.putInt(key,value);
        editor.apply();
    }

    public void setBoolean(String key, Boolean value){
        editor = prefs.edit();
        editor.putBoolean(key,value);
        editor.apply();
    }

    public String getString(String key, String defaultValue){
        return prefs.getString(key,defaultValue);
    }

    public int getInteger(String key, int defaultValue){
        return prefs.getInt(key,defaultValue);
    }

    public boolean getBoolean(String key, boolean defaultValue){
        return prefs.getBoolean(key,defaultValue);
    }

    public void setStringSet(String key, Set<String> value){
        editor = prefs.edit();
        editor.putStringSet(key,value);
        editor.apply();
    }

    public Set<String> getStringSet(String key, Set<String> defaultValue){
        return prefs.getStringSet(key,defaultValue);
    }

    public void setLong(String key, long value){
        editor = prefs.edit();
        editor.putLong(key,value);
        editor.apply();
    }

    public long getLong(String key, long defaultValue){
        return prefs.getLong(key,defaultValue);
    }

}