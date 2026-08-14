package com.smartdigimkt.p1397r2;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C18787n extends AbstractC18770a0 {
    public C18787n(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.getAttributeValue(null, "type");
        xmlPullParser.require(2, null, "Extension");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name == null || !name.equals("AdVerifications")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "AdVerifications");
                    ArrayList arrayList = new ArrayList();
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 == null || !name2.equals("Verification")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Verification");
                                arrayList.add(new C18774c0(xmlPullParser));
                                xmlPullParser.require(3, null, "Verification");
                            }
                        }
                    }
                    xmlPullParser.require(3, null, "AdVerifications");
                }
            }
        }
    }
}
