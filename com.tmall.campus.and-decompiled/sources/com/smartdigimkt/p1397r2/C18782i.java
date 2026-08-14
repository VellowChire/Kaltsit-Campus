package com.smartdigimkt.p1397r2;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18782i extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final C18793t f68783a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f68784b;

    /* JADX INFO: renamed from: c */
    public final C18796w f68785c;

    public C18782i(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Creative");
        xmlPullParser.getAttributeValue(null, "id");
        xmlPullParser.getAttributeValue(null, "sequence");
        xmlPullParser.getAttributeValue(null, "adID");
        xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("CreativeExtensions")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else if (name != null && name.equals("Linear")) {
                    xmlPullParser.require(2, null, "Linear");
                    this.f68783a = new C18793t(xmlPullParser);
                    xmlPullParser.require(3, null, "Linear");
                } else if (name != null && name.equals("CompanionAds")) {
                    xmlPullParser.require(2, null, "CompanionAds");
                    ArrayList arrayList = new ArrayList();
                    xmlPullParser.require(2, null, "CompanionAds");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 == null || !name2.equals("Companion")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Companion");
                                arrayList.add(new C18780g(xmlPullParser));
                                xmlPullParser.require(3, null, "Companion");
                            }
                        }
                    }
                    this.f68784b = arrayList;
                    xmlPullParser.require(3, null, "CompanionAds");
                } else if (name == null || !name.equals("NonLinearAds")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "NonLinearAds");
                    this.f68785c = new C18796w(xmlPullParser);
                    xmlPullParser.require(3, null, "NonLinearAds");
                }
            }
        }
    }
}
