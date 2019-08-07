//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.jfp.engine.util.xml;

import android.util.Xml;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class XmlParser {
    public XmlParser() {
    }

    public static XmlNode parse(InputStream in) {
        try {
            XmlPullParser xpp = Xml.newPullParser();
            xpp.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xpp.setInput(in, (String)null);
            int eventType = xpp.getEventType();
            if (eventType == 0) {
                XmlNode parent = new XmlNode("xml");
                loadNode(xpp, parent);
                XmlNode var4 = parent.getChild("COLLADA");
                return var4;
            }
        } catch (XmlPullParserException var15) {
            throw new RuntimeException(var15);
        } catch (IOException var16) {
            throw new RuntimeException(var16);
        } finally {
            try {
                in.close();
            } catch (IOException var14) {
                throw new RuntimeException(var14);
            }
        }

        return null;
    }

    private static void loadNode(XmlPullParser xpp, XmlNode parentNode) throws XmlPullParserException, IOException {
        for(int eventType = xpp.next(); eventType != 1; eventType = xpp.next()) {
            if (eventType != 2) {
                if (eventType == 3) {
                    return;
                }

                if (eventType == 4) {
                    parentNode.setData(xpp.getText());
                }
            } else {
                XmlNode childNode = new XmlNode(xpp.getName());

                for(int i = 0; i < xpp.getAttributeCount(); ++i) {
                    childNode.addAttribute(xpp.getAttributeName(i), xpp.getAttributeValue(i));
                }

                parentNode.addChild(childNode);
                loadNode(xpp, childNode);
            }
        }

    }
}
