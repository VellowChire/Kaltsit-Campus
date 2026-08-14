package com.smartdigimkt.p1397r2;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.d0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18776d0 extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final C18777e f68770a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f68771b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f68772c = new ArrayList();

    public C18776d0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "VideoClicks");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("ClickThrough")) {
                    xmlPullParser.require(2, null, "ClickThrough");
                    this.f68770a = new C18777e(xmlPullParser);
                    xmlPullParser.require(3, null, "ClickThrough");
                } else if (name != null && name.equals("ClickTracking")) {
                    xmlPullParser.require(2, null, "ClickTracking");
                    this.f68771b.add(new C18779f(xmlPullParser));
                    xmlPullParser.require(3, null, "ClickTracking");
                } else if (name == null || !name.equals("CustomClick")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "CustomClick");
                    this.f68772c.add(new C18783j(xmlPullParser));
                    xmlPullParser.require(3, null, "CustomClick");
                }
            }
        }
    }
}
