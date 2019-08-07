//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android.assets;

import com.jfp.engine.util.android.AndroidURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

public class Handler extends URLStreamHandler {
    public Handler() {
    }

    protected URLConnection openConnection(URL url) {
        return new AndroidURLConnection(url);
    }
}
