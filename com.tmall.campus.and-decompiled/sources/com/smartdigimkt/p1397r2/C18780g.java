package com.smartdigimkt.p1397r2;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18780g extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final String f68776a;

    /* JADX INFO: renamed from: b */
    public final String f68777b;

    /* JADX INFO: renamed from: c */
    public final C18797x f68778c;

    /* JADX INFO: renamed from: d */
    public final C18789p f68779d;

    /* JADX INFO: renamed from: e */
    public final C18788o f68780e;

    /* JADX INFO: renamed from: f */
    public final C18781h f68781f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f68782g;

    public C18780g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Companion");
        xmlPullParser.getAttributeValue(null, "id");
        this.f68776a = xmlPullParser.getAttributeValue(null, "width");
        this.f68777b = xmlPullParser.getAttributeValue(null, "height");
        xmlPullParser.getAttributeValue(null, "assetWidth");
        xmlPullParser.getAttributeValue(null, "assetHeight");
        xmlPullParser.getAttributeValue(null, "expandedWidth");
        xmlPullParser.getAttributeValue(null, "expandedHeight");
        xmlPullParser.getAttributeValue(null, "apiFramework");
        xmlPullParser.getAttributeValue(null, "adSlotID");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("StaticResource")) {
                    xmlPullParser.require(2, null, "StaticResource");
                    this.f68778c = new C18797x(xmlPullParser);
                    xmlPullParser.require(3, null, "StaticResource");
                } else if (name != null && name.equals("IFrameResource")) {
                    xmlPullParser.require(2, null, "IFrameResource");
                    this.f68779d = new C18789p(xmlPullParser);
                    xmlPullParser.require(3, null, "IFrameResource");
                } else if (name != null && name.equals("HTMLResource")) {
                    xmlPullParser.require(2, null, "HTMLResource");
                    this.f68780e = new C18788o(xmlPullParser);
                    xmlPullParser.require(3, null, "HTMLResource");
                } else if (name != null && name.equals("AdParameters")) {
                    xmlPullParser.require(2, null, "AdParameters");
                    xmlPullParser.getAttributeValue(null, "xmlEncoded");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "AdParameters");
                } else if (name != null && name.equals("AltText")) {
                    xmlPullParser.require(2, null, "AltText");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "AltText");
                } else if (name != null && name.equals("CompanionClickThrough")) {
                    xmlPullParser.require(2, null, "CompanionClickThrough");
                    xmlPullParser.getAttributeValue(null, "id");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "CompanionClickThrough");
                } else if (name != null && name.equals("CompanionClickTracking")) {
                    xmlPullParser.require(2, null, "CompanionClickTracking");
                    this.f68781f = new C18781h(xmlPullParser);
                    xmlPullParser.require(3, null, "CompanionClickTracking");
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
                    this.f68782g = arrayList;
                    xmlPullParser.require(3, null, "TrackingEvents");
                }
            }
        }
    }
}
