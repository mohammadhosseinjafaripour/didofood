//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.android;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;

public class AndroidURLConnection extends URLConnection {
    private InputStream stream;

    public AndroidURLConnection(URL url) {
        super(url);
    }

    public void connect() throws IOException {
        if (this.stream == null) {
            try {
                this.stream = ContentUtils.getInputStream(this.url.toURI());
            } catch (URISyntaxException var2) {
                Log.e("Handler", var2.getMessage(), var2);
                throw new IOException("Error opening stream " + this.url + ". " + var2.getMessage());
            }
        }

    }

    public InputStream getInputStream() throws IOException {
        this.connect();
        return this.stream;
    }
}
