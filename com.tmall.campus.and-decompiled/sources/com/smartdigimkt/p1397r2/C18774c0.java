package com.smartdigimkt.p1397r2;

import com.mobile.auth.gatewayauth.Constant;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.smartdigimkt.r2.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18774c0 extends AbstractC18770a0 {
    public C18774c0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.getAttributeValue(null, Constant.LOGIN_ACTIVITY_VENDOR_KEY);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals("JavaScriptResource")) {
                    xmlPullParser.require(2, null, "JavaScriptResource");
                    xmlPullParser.getAttributeValue(null, "apiFramework");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "JavaScriptResource");
                } else if (name == null || !name.equals("VerificationParameters")) {
                    AbstractC18770a0.m77573b(xmlPullParser);
                } else {
                    xmlPullParser.require(2, null, "VerificationParameters");
                    AbstractC18770a0.m77572a(xmlPullParser);
                    xmlPullParser.require(3, null, "VerificationParameters");
                }
            }
        }
    }
}
