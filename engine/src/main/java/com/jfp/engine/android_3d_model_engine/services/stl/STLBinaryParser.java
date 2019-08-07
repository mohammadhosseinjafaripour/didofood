//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.stl;

import com.jfp.engine.util.io.ProgressMonitorInputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;

class STLBinaryParser extends STLParser {
    private static int HEADER_SIZE = 84;
    private static int RECORD_SIZE = 50;
    private static int COMMENT_SIZE = 80;
    private BufferedInputStream itsStream;
    private byte[] itsReadBuffer = new byte[48];
    private int[] itsDataBuffer = new int[12];

    public STLBinaryParser() {
    }

    public STLBinaryParser(boolean strict) {
        super(strict);
    }

    public void close() throws IOException {
        if (this.itsStream != null) {
            this.itsStream.close();
        }

    }

    public boolean parse(URL url) throws IllegalArgumentException, IOException {
        InputStream stream = null;
        int length = -1;

        try {
            URLConnection connection = url.openConnection();
            stream = connection.getInputStream();
            length = connection.getContentLength();
        } catch (IOException var5) {
            if (stream != null) {
                stream.close();
            }
        }

        this.itsStream = new BufferedInputStream(stream);
        return this.parse(length);
    }

    public boolean parse(URL url, Component parentComponent) throws IllegalArgumentException, IOException {
        InputStream stream = null;
        int length = -1;

        try {
            URLConnection connection = url.openConnection();
            stream = connection.getInputStream();
            length = connection.getContentLength();
        } catch (IOException var6) {
            if (stream != null) {
                stream.close();
            }
        }

        stream = new ProgressMonitorInputStream(parentComponent, "parsing " + url.toString(), stream);
        this.itsStream = new BufferedInputStream(stream);
        return this.parse(length);
    }

    private boolean parse(int length) throws IllegalArgumentException, IOException {
        try {
            for(int i = 0; i < COMMENT_SIZE; ++i) {
                this.itsStream.read();
            }

            this.itsNumOfObjects = 1;
            this.itsNumOfFacets = new int[]{LittleEndianConverter.read4ByteBlock(this.itsStream)};
            this.itsNames = new String[1];
            String msg;
            if (this.strictParsing && length != -1 && length != this.itsNumOfFacets[0] * RECORD_SIZE + HEADER_SIZE) {
                msg = "File size does not match the expected size for the given number of facets. Given " + this.itsNumOfFacets[0] + " facets for a total size of " + (this.itsNumOfFacets[0] * RECORD_SIZE + HEADER_SIZE) + " but the file size is " + length;
                this.close();
                throw new IllegalArgumentException(msg);
            } else {
                if (!this.strictParsing && length != -1 && length != this.itsNumOfFacets[0] * RECORD_SIZE + HEADER_SIZE) {
                    msg = "File size does not match the expected size for the given number of facets. Given " + this.itsNumOfFacets[0] + " facets for a total size of " + (this.itsNumOfFacets[0] * RECORD_SIZE + HEADER_SIZE) + " but the file size is " + length;
                    if (this.parsingMessages == null) {
                        this.parsingMessages = new ArrayList();
                    }

                    this.parsingMessages.add(msg);
                }

                return false;
            }
        } catch (IOException var3) {
            this.close();
            throw var3;
        }
    }

    public boolean getNextFacet(double[] normal, double[][] vertices) throws IOException {
        LittleEndianConverter.read(this.itsReadBuffer, this.itsDataBuffer, 0, 12, this.itsStream);
        boolean nan_found = false;

        int i;
        for(i = 0; i < 3; ++i) {
            normal[i] = (double)Float.intBitsToFloat(this.itsDataBuffer[i]);
            if (Double.isNaN(normal[i]) || Double.isInfinite(normal[i])) {
                nan_found = true;
            }
        }

        if (nan_found) {
            normal[0] = 0.0D;
            normal[1] = 0.0D;
            normal[2] = 0.0D;
        }

        for(i = 0; i < 3; ++i) {
            for(int j = 0; j < 3; ++j) {
                vertices[i][j] = (double)Float.intBitsToFloat(this.itsDataBuffer[i * 3 + j + 3]);
            }
        }

        this.itsStream.read();
        this.itsStream.read();
        return true;
    }
}
