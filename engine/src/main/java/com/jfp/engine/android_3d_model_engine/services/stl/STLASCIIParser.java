//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.stl;

import com.jfp.engine.util.io.ProgressMonitorInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.StringTokenizer;

class STLASCIIParser extends STLParser {
    private static final String UNKNOWN_KEYWORD_MSG_PROP = "org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg";
    private static final String EMPTY_FILE_MSG_PROP = "org.j3d.loaders.stl.STLASCIIParser.emptyFileMsg";
    private static final String INVALID_NORMAL_DATA_MSG_PROP = "org.j3d.loaders.stl.STLASCIIParser.invalidNormalDataMsg";
    private static final String INVALID_VERTEX_DATA_MSG_PROP = "org.j3d.loaders.stl.STLASCIIParser.invalidVertexDataMsg";
    private static final String EOF_WTF_MSG_PROP = "org.j3d.loaders.stl.STLASCIIParser.unexpectedEofMsg";
    private BufferedReader itsReader;
    private int lineCount;

    public STLASCIIParser() {
    }

    public STLASCIIParser(boolean strict) {
        super(strict);
    }

    public void close() throws IOException {
        if (this.itsReader != null) {
            this.itsReader.close();
        }

    }

    public boolean getNextFacet(double[] normal, double[][] vertices) throws IOException {
        String input_line = this.readLine();
        if (input_line == null) {
            return false;
        } else {
            StringTokenizer strtok = new StringTokenizer(input_line);
            String token = strtok.nextToken();
            if (token.equals("solid")) {
                input_line = this.readLine();
                strtok = new StringTokenizer(input_line);
                token = strtok.nextToken();
                this.lineCount = 1;
            }

            if (!token.equals("endsolid") && !input_line.contains("end solid")) {
                I18nManager intl_mgr;
                String msg;
                if (!token.equals("facet")) {
                    this.close();
                    intl_mgr = I18nManager.getManager();
                    msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount + " word: " + token;
                    throw new IllegalArgumentException(msg);
                } else {
                    token = strtok.nextToken();
                    if (!token.equals("normal")) {
                        this.close();
                        intl_mgr = I18nManager.getManager();
                        msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                        throw new IllegalArgumentException(msg);
                    } else {
                        this.readNormal(strtok, normal);
                        input_line = this.readLine();
                        if (input_line == null) {
                            return false;
                        } else {
                            strtok = new StringTokenizer(input_line);
                            token = strtok.nextToken();
                            ++this.lineCount;
                            if (!token.equals("outer")) {
                                this.close();
                                intl_mgr = I18nManager.getManager();
                                msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                                throw new IllegalArgumentException(msg);
                            } else {
                                token = strtok.nextToken();
                                if (!token.equals("loop")) {
                                    this.close();
                                    intl_mgr = I18nManager.getManager();
                                    msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                                    throw new IllegalArgumentException(msg);
                                } else {
                                    for(int i = 0; i < 3; ++i) {
                                        input_line = this.readLine();
                                        strtok = new StringTokenizer(input_line);
                                        ++this.lineCount;
                                        token = strtok.nextToken();
                                        if (!token.equals("vertex")) {
                                            this.close();
                                             intl_mgr = I18nManager.getManager();
                                             msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                                            throw new IllegalArgumentException(msg);
                                        }

                                        this.readCoordinate(strtok, vertices[i]);
                                    }

                                    input_line = this.readLine();
                                    if (input_line == null) {
                                        return false;
                                    } else {
                                        strtok = new StringTokenizer(input_line);
                                        token = strtok.nextToken();
                                        ++this.lineCount;
                                        if (!token.equals("endloop")) {
                                            this.close();
                                            intl_mgr = I18nManager.getManager();
                                            msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                                            throw new IllegalArgumentException(msg);
                                        } else {
                                            input_line = this.readLine();
                                            if (input_line == null) {
                                                return false;
                                            } else {
                                                strtok = new StringTokenizer(input_line);
                                                token = strtok.nextToken();
                                                ++this.lineCount;
                                                if (!token.equals("endfacet")) {
                                                    this.close();
                                                    intl_mgr = I18nManager.getManager();
                                                    msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                                                    throw new IllegalArgumentException(msg);
                                                } else {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                try {
                    return this.getNextFacet(normal, vertices);
                } catch (IOException var9) {
                    return false;
                }
            }
        }
    }

    public boolean parse(URL url, Component parentComponent) throws InterruptedIOException, IOException {
        InputStream stream = null;

        try {
            stream = url.openStream();
        } catch (IOException var12) {
            if (stream != null) {
                stream.close();
            }

            throw var12;
        }

        stream = new ProgressMonitorInputStream(parentComponent, "analyzing " + url.toString(), stream);
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        boolean isAscii = false;

        try {
            isAscii = this.parse(reader);
        } finally {
            reader.close();
        }

        if (!isAscii) {
            return false;
        } else {
            try {
                stream = url.openStream();
            } catch (IOException var10) {
                stream.close();
                throw var10;
            }

            stream = new ProgressMonitorInputStream(parentComponent, "parsing " + url.toString(), stream);
            reader = new BufferedReader(new InputStreamReader(stream));
            this.itsReader = reader;
            return true;
        }
    }

    public boolean parse(URL url) throws IOException {
        InputStream stream = null;

        try {
            stream = url.openStream();
        } catch (IOException var14) {
            if (stream != null) {
                stream.close();
            }

            throw var14;
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        boolean isAscii = false;

        try {
            isAscii = this.parse(reader);
        } catch (InterruptedIOException var12) {
            var12.printStackTrace();
        } finally {
            reader.close();
        }

        if (!isAscii) {
            return false;
        } else {
            try {
                stream = url.openStream();
            } catch (IOException var11) {
                stream.close();
                throw var11;
            }

            reader = new BufferedReader(new InputStreamReader(stream));
            this.itsReader = reader;
            return true;
        }
    }

    private boolean parse(BufferedReader reader) throws IOException, IllegalArgumentException {
        int numOfObjects = 0;
        int numOfFacets = 0;
        ArrayList<Integer> facetsPerObject = new ArrayList(10);
        ArrayList<String> names = new ArrayList(10);
        boolean isAscii = true;
        this.itsReader = reader;
        String line = this.readLine();
        int line_count = 1;
        line = line.trim();
        if (!line.startsWith("solid")) {
            return false;
        } else {
            if (line.length() > 6) {
                names.add(line.substring(6));
            } else {
                names.add(String.valueOf((Object)null));
            }

            line = this.readLine();
            String msg;
            I18nManager intl_mgr;
            if (line == null) {
                intl_mgr = I18nManager.getManager();
                msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.emptyFileMsg");
                throw new IllegalArgumentException(msg);
            } else {
                int i;
                for(; line != null; line = this.readLine()) {
                    ++line_count;
                    if (line.indexOf("facet") < 0) {
                        if (line.indexOf("endsolid") < 0 && line.indexOf("end solid") < 0) {
                            if (line.indexOf("solid") >= 0) {
                                line = line.trim();
                                if (line.length() > 6) {
                                    names.add(line.substring(6));
                                }
                            } else {
                                line = line.trim();
                                if (line.length() != 0) {
                                    intl_mgr = I18nManager.getManager();
                                    msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidKeywordMsg") + ": " + this.lineCount;
                                    throw new IllegalArgumentException(msg);
                                }
                            }
                        } else {
                            facetsPerObject.add(new Integer(numOfFacets));
                            numOfFacets = 0;
                            ++numOfObjects;
                        }
                    } else {
                        ++numOfFacets;

                        for(i = 0; i < 6; ++i) {
                            this.readLine();
                        }

                        line_count += 6;
                    }
                }

                if (numOfFacets > 0 && numOfObjects == 0) {
                    numOfObjects = 1;
                    facetsPerObject.add(new Integer(numOfFacets));
                }

                this.itsNumOfObjects = numOfObjects;
                this.itsNumOfFacets = new int[numOfObjects];
                this.itsNames = new String[numOfObjects];

                for(i = 0; i < numOfObjects; ++i) {
                    Integer num = (Integer)facetsPerObject.get(i);
                    this.itsNumOfFacets[i] = num;
                    this.itsNames[i] = (String)names.get(i);
                }

                return true;
            }
        }
    }

    private void readNormal(StringTokenizer strtok, double[] vector) throws IOException {
        boolean error_found = false;

        for(int i = 0; i < 3; ++i) {
            String num_str = strtok.nextToken();

            try {
                vector[i] = Double.parseDouble(num_str);
            } catch (NumberFormatException var9) {
                if (this.strictParsing) {
                    I18nManager intl_mgr = I18nManager.getManager();
                    String msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidNormalDataMsg") + num_str;
                    throw new IllegalArgumentException(msg);
                }

                error_found = true;
            }
        }

        if (error_found) {
            vector[0] = 0.0D;
            vector[1] = 0.0D;
            vector[2] = 0.0D;
        }

    }

    private void readCoordinate(StringTokenizer strtok, double[] vector) throws IOException {
        for(int i = 0; i < 3; ++i) {
            String num_str = strtok.nextToken();
            boolean var5 = false;

            try {
                vector[i] = Double.parseDouble(num_str);
            } catch (NumberFormatException var12) {
                if (this.strictParsing) {
                    I18nManager intl_mgr = I18nManager.getManager();
                    String msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidVertexDataMsg") + ": Cannot parse vertex: " + num_str;
                    throw new IllegalArgumentException(msg);
                }

                String new_str = num_str.replace(",", ".");

                try {
                    vector[i] = Double.parseDouble(new_str);
                } catch (NumberFormatException var11) {
                    I18nManager intl_mgr = I18nManager.getManager();
                    String msg = intl_mgr.getString("org.j3d.loaders.stl.STLASCIIParser.invalidVertexDataMsg") + ": Cannot parse vertex: " + num_str;
                    throw new IllegalArgumentException(msg);
                }
            }
        }

    }

    private String readLine() throws IOException {
        String input_line = "";

        while(input_line.length() == 0) {
            input_line = this.itsReader.readLine();
            if (input_line == null) {
                break;
            }

            if (input_line.length() > 0 && Character.isWhitespace(input_line.charAt(0))) {
                input_line = input_line.trim();
            }
        }

        return input_line;
    }
}
