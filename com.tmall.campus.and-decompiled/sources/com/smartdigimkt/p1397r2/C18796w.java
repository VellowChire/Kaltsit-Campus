package com.smartdigimkt.p1397r2;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C18796w extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f68800a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f68801b;

    public C18796w(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "NonLinearAds");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("NonLinear")) {
                    xmlPullParser.require(2, null, "NonLinear");
                    this.f68800a.add(new C18795v(xmlPullParser));
                    xmlPullParser.require(3, null, "NonLinear");
                } else if (name == null || !name.equals("TrackingEvents")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "TrackingEvents");
                    ArrayList arrayList = new ArrayList();
                    xmlPullParser.require(2, null, "TrackingEvents");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 == null || !name2.equals("Tracking")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Tracking");
                                arrayList.add(new C18798y(xmlPullParser));
                                xmlPullParser.require(3, null, "Tracking");
                            }
                        }
                    }
                    this.f68801b = arrayList;
                    xmlPullParser.require(3, null, "TrackingEvents");
                }
            }
        }
    }
}
