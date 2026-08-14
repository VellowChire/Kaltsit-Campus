package com.smartdigimkt.p1397r2;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.e0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18778e0 extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final C18772b0 f68773a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f68774b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f68775c;

    public C18778e0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Wrapper");
        xmlPullParser.getAttributeValue(null, "followAdditionalWrappers");
        xmlPullParser.getAttributeValue(null, "allowMultipleAds");
        xmlPullParser.getAttributeValue(null, "fallbackOnNoAd");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("AdSystem")) {
                    xmlPullParser.require(2, null, "AdSystem");
                    xmlPullParser.getAttributeValue(null, "version");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "AdSystem");
                } else if (name != null && name.equals(AtomString.ATOM_Error)) {
                    xmlPullParser.require(2, null, AtomString.ATOM_Error);
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, AtomString.ATOM_Error);
                } else if (name != null && name.equals("VASTAdTagURI")) {
                    xmlPullParser.require(2, null, "VASTAdTagURI");
                    this.f68773a = new C18772b0(xmlPullParser);
                    xmlPullParser.require(3, null, "VASTAdTagURI");
                } else if (name != null && name.equals("Impression")) {
                    if (this.f68774b == null) {
                        this.f68774b = new ArrayList();
                    }
                    xmlPullParser.require(2, null, "Impression");
                    this.f68774b.add(new C18791r(xmlPullParser));
                    xmlPullParser.require(3, null, "Impression");
                } else if (name != null && name.equals("Creatives")) {
                    xmlPullParser.require(2, null, "Creatives");
                    ArrayList arrayList = new ArrayList();
                    xmlPullParser.require(2, null, "Creatives");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 == null || !name2.equals("Creative")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Creative");
                                arrayList.add(new C18782i(xmlPullParser));
                                xmlPullParser.require(3, null, "Creative");
                            }
                        }
                    }
                    this.f68775c = arrayList;
                    xmlPullParser.require(3, null, "Creatives");
                } else if (name == null || !name.equals("Extensions")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "Extensions");
                    ArrayList arrayList2 = new ArrayList();
                    xmlPullParser.require(2, null, "Extensions");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name3 = xmlPullParser.getName();
                            if (name3 == null || !name3.equals("Extension")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Extension");
                                arrayList2.add(new C18787n(xmlPullParser));
                                xmlPullParser.require(3, null, "Extension");
                            }
                        }
                    }
                    xmlPullParser.require(3, null, "Extensions");
                }
            }
        }
    }
}
