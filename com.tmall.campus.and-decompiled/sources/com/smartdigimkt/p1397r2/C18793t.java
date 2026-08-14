package com.smartdigimkt.p1397r2;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C18793t extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final String f68791a;

    /* JADX INFO: renamed from: b */
    public final C18785l f68792b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f68793c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f68794d;

    /* JADX INFO: renamed from: e */
    public final C18776d0 f68795e;

    public C18793t(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Linear");
        this.f68791a = xmlPullParser.getAttributeValue(null, "skipoffset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("AdParameters")) {
                    xmlPullParser.require(2, null, "AdParameters");
                    xmlPullParser.getAttributeValue(null, "xmlEncoded");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "AdParameters");
                } else if (name != null && name.equals("Duration")) {
                    xmlPullParser.require(2, null, "Duration");
                    this.f68792b = new C18785l(xmlPullParser);
                    xmlPullParser.require(3, null, "Duration");
                } else if (name != null && name.equals("MediaFiles")) {
                    xmlPullParser.require(2, null, "MediaFiles");
                    ArrayList arrayList = new ArrayList();
                    xmlPullParser.require(2, null, "MediaFiles");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 == null || !name2.equals("MediaFile")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "MediaFile");
                                arrayList.add(new C18794u(xmlPullParser));
                                xmlPullParser.require(3, null, "MediaFile");
                            }
                        }
                    }
                    this.f68793c = arrayList;
                    xmlPullParser.require(3, null, "MediaFiles");
                } else if (name != null && name.equals("TrackingEvents")) {
                    xmlPullParser.require(2, null, "TrackingEvents");
                    ArrayList arrayList2 = new ArrayList();
                    xmlPullParser.require(2, null, "TrackingEvents");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name3 = xmlPullParser.getName();
                            if (name3 == null || !name3.equals("Tracking")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Tracking");
                                arrayList2.add(new C18798y(xmlPullParser));
                                xmlPullParser.require(3, null, "Tracking");
                            }
                        }
                    }
                    this.f68794d = arrayList2;
                    xmlPullParser.require(3, null, "TrackingEvents");
                } else if (name != null && name.equals("VideoClicks")) {
                    xmlPullParser.require(2, null, "VideoClicks");
                    this.f68795e = new C18776d0(xmlPullParser);
                    xmlPullParser.require(3, null, "VideoClicks");
                } else if (name == null || !name.equals("Icons")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "Icons");
                    ArrayList arrayList3 = new ArrayList();
                    xmlPullParser.require(2, null, "Icons");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name4 = xmlPullParser.getName();
                            if (name4 == null || !name4.equals("Icon")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Icon");
                                arrayList3.add(new C18790q(xmlPullParser));
                                xmlPullParser.require(3, null, "Icon");
                            }
                        }
                    }
                    xmlPullParser.require(3, null, "Icons");
                }
            }
        }
    }
}
