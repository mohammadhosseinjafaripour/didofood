//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.io;

import android.app.Activity;
import java.io.IOException;
import java.io.InputStream;

public class ProgressMonitorInputStream extends InputStream {
    private final Activity parentActivity;
    private final InputStream stream;

    public ProgressMonitorInputStream(Activity parentActivity, String text, InputStream stream) {
        this.parentActivity = parentActivity;
        this.stream = stream;
    }

    public int read() throws IOException {
        return this.stream.read();
    }
}
