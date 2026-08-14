package com.smartdigimkt.p1397r2;

import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C18792s extends AbstractC18770a0 {

    /* JADX INFO: renamed from: a */
    public final C18771b f68786a;

    /* JADX INFO: renamed from: b */
    public final C18784k f68787b;

    /* JADX INFO: renamed from: c */
    public final C18786m f68788c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f68789d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f68790e;

    public C18792s(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "InLine");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("AdSystem")) {
                    xmlPullParser.require(2, null, "AdSystem");
                    xmlPullParser.getAttributeValue(null, "version");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "AdSystem");
                } else if (name != null && name.equals("AdTitle")) {
                    xmlPullParser.require(2, null, "AdTitle");
                    this.f68786a = new C18771b(xmlPullParser);
                    xmlPullParser.require(3, null, "AdTitle");
                } else if (name != null && name.equals("Description")) {
                    xmlPullParser.require(2, null, "Description");
                    this.f68787b = new C18784k(xmlPullParser);
                    xmlPullParser.require(3, null, "Description");
                } else if (name != null && name.equals("Advertiser")) {
                    xmlPullParser.require(2, null, "Advertiser");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "Advertiser");
                } else if (name != null && name.equals("Pricing")) {
                    xmlPullParser.require(2, null, "Pricing");
                    xmlPullParser.getAttributeValue(null, "model");
                    xmlPullParser.getAttributeValue(null, "currency");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "Pricing");
                } else if (name != null && name.equals("Survey")) {
                    xmlPullParser.require(2, null, "Survey");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "Survey");
                } else if (name != null && name.equals(AtomString.ATOM_Error)) {
                    xmlPullParser.require(2, null, AtomString.ATOM_Error);
                    this.f68788c = new C18786m(xmlPullParser);
                    xmlPullParser.require(3, null, AtomString.ATOM_Error);
                } else if (name != null && name.equals("Impression")) {
                    if (this.f68789d == null) {
                        this.f68789d = new ArrayList();
                    }
                    xmlPullParser.require(2, null, "Impression");
                    this.f68789d.add(new C18791r(xmlPullParser));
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
                    this.f68790e = arrayList;
                    xmlPullParser.require(3, null, "Creatives");
                } else if (name != null && name.equals("Extensions")) {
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
                } else if (name == null || !name.equals("AdVerifications")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "AdVerifications");
                    ArrayList arrayList3 = new ArrayList();
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name4 = xmlPullParser.getName();
                            if (name4 == null || !name4.equals("Verification")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "Verification");
                                arrayList3.add(new C18774c0(xmlPullParser));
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
