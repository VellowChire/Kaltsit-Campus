package com.smartdigimkt.p1397r2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C18790q extends AbstractC18770a0 {
    public C18790q(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "Icon");
        xmlPullParser.getAttributeValue(null, "program");
        xmlPullParser.getAttributeValue(null, "width");
        xmlPullParser.getAttributeValue(null, "height");
        xmlPullParser.getAttributeValue(null, "xPosition");
        xmlPullParser.getAttributeValue(null, "yPosition");
        xmlPullParser.getAttributeValue(null, "duration");
        xmlPullParser.getAttributeValue(null, TypedValues.CycleType.S_WAVE_OFFSET);
        xmlPullParser.getAttributeValue(null, "apiFramework");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("StaticResource")) {
                    xmlPullParser.require(2, null, "StaticResource");
                    xmlPullParser.getAttributeValue(null, "creativeType");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "StaticResource");
                } else if (name != null && name.equals("IFrameResource")) {
                    xmlPullParser.require(2, null, "IFrameResource");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "IFrameResource");
                } else if (name != null && name.equals("HTMLResource")) {
                    xmlPullParser.require(2, null, "HTMLResource");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "HTMLResource");
                } else if (name != null && name.equals("IconClicks")) {
                    xmlPullParser.require(2, null, "IconClicks");
                    xmlPullParser.require(2, null, "IconClicks");
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            String name2 = xmlPullParser.getName();
                            if (name2 != null && name2.equals("IconClickThrough")) {
                                xmlPullParser.require(2, null, "IconClickThrough");
                                AbstractC18770a0.m77572a(xmlPullParser);
                                xmlPullParser.require(3, null, "IconClickThrough");
                            } else if (name2 == null || !name2.equals("IconClickTracking")) {
                                AbstractC18770a0.m77573b(xmlPullParser);
                            } else {
                                xmlPullParser.require(2, null, "IconClickTracking");
                                xmlPullParser.getAttributeValue(null, "id");
                                AbstractC18770a0.m77572a(xmlPullParser);
                                xmlPullParser.require(3, null, "IconClickTracking");
                            }
                        }
                    }
                    xmlPullParser.require(3, null, "IconClicks");
                } else if (name == null || !name.equals("IconViewTracking")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "IconViewTracking");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "IconViewTracking");
                }
            }
        }
    }
}
