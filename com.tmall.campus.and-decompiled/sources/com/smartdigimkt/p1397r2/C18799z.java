package com.smartdigimkt.p1397r2;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C18799z extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f68805a;

    public C18799z(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "VAST");
        xmlPullParser.getAttributeValue(null, "version");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(AtomString.ATOM_Error)) {
                    xmlPullParser.require(2, null, AtomString.ATOM_Error);
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, AtomString.ATOM_Error);
                } else if (name == null || !name.equals("Ad")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    if (this.f68805a == null) {
                        this.f68805a = new ArrayList();
                    }
                    xmlPullParser.require(2, null, "Ad");
                    this.f68805a.add(new C18769a(xmlPullParser));
                    xmlPullParser.require(3, null, "Ad");
                }
            }
        }
    }
}
