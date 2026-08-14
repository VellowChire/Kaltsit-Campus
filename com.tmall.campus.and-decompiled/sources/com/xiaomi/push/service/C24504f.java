package com.xiaomi.push.service;

import com.xiaomi.push.C24317fz;
import com.xiaomi.push.C24328gj;
import com.xiaomi.push.C24332gn;
import com.xiaomi.push.InterfaceC24327gi;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.xiaomi.push.service.f */
/* JADX INFO: loaded from: classes8.dex */
public class C24504f implements InterfaceC24327gi {
    /* JADX INFO: renamed from: a */
    public static C24317fz m86233a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArr;
        String[] strArr2;
        String strTrim;
        ArrayList arrayList;
        if (xmlPullParser.getEventType() != 2) {
            return null;
        }
        String name = xmlPullParser.getName();
        String namespace = xmlPullParser.getNamespace();
        if (xmlPullParser.getAttributeCount() > 0) {
            String[] strArr3 = new String[xmlPullParser.getAttributeCount()];
            String[] strArr4 = new String[xmlPullParser.getAttributeCount()];
            for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                strArr3[i] = xmlPullParser.getAttributeName(i);
                strArr4[i] = C24332gn.m85053b(xmlPullParser.getAttributeValue(i));
            }
            strArr = strArr3;
            strTrim = null;
            arrayList = null;
            strArr2 = strArr4;
        } else {
            strArr = null;
            strArr2 = null;
            strTrim = null;
            arrayList = null;
        }
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3) {
                return new C24317fz(name, namespace, strArr, strArr2, strTrim, arrayList);
            }
            if (next == 4) {
                strTrim = xmlPullParser.getText().trim();
            } else if (next == 2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C24317fz c24317fzM86233a = m86233a(xmlPullParser);
                if (c24317fzM86233a != null) {
                    arrayList.add(c24317fzM86233a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86234a() {
        C24328gj.m85034a().m85038a("all", "xm:chat", this);
    }

    /* JADX INFO: renamed from: b */
    public C24317fz m86235b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1 && eventType != 2) {
            eventType = xmlPullParser.next();
        }
        if (eventType == 2) {
            return m86233a(xmlPullParser);
        }
        return null;
    }
}
