//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.android_3d_model_engine.services.stl;

import java.io.IOException;
import java.net.URL;
import java.util.List;

abstract class STLParser {
    protected int itsNumOfObjects;
    protected int[] itsNumOfFacets;
    protected String[] itsNames;
    protected boolean strictParsing;
    protected List<String> parsingMessages;

    public STLParser() {
        this(false);
    }

    public STLParser(boolean strict) {
        this.itsNumOfObjects = 0;
        this.itsNumOfFacets = null;
        this.itsNames = null;
        this.strictParsing = strict;
    }

    String[] getObjectNames() {
        return this.itsNames;
    }

    int[] getNumOfFacets() {
        return this.itsNumOfFacets;
    }

    int getNumOfObjects() {
        return this.itsNumOfObjects;
    }

    public List<String> getParsingMessages() {
        return this.parsingMessages;
    }

    abstract void close() throws IOException;

    abstract boolean parse(URL var1) throws IOException;

    abstract boolean parse(URL var1, Component var2) throws IllegalArgumentException, IOException;

    abstract boolean getNextFacet(double[] var1, double[][] var2) throws IllegalArgumentException, IOException;
}
