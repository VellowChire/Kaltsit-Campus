package com.xiaomi.push;

import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.xiaomi.push.ff */
/* JADX INFO: loaded from: classes8.dex */
public class C24297ff {

    /* JADX INFO: renamed from: a */
    public XmlPullParser f76653a;

    public C24297ff() {
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.f76653a = xmlPullParserNewPullParser;
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC24321gc m84864a(byte[] bArr, AbstractC24303fl abstractC24303fl) throws XmlPullParserException, C24314fw, IOException {
        String name;
        String str;
        this.f76653a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f76653a.next();
        int eventType = this.f76653a.getEventType();
        String name2 = this.f76653a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name2.equals("message")) {
            return C24329gk.m85042a(this.f76653a);
        }
        if (name2.equals("iq")) {
            return C24329gk.m85041a(this.f76653a, abstractC24303fl);
        }
        if (name2.equals("presence")) {
            return C24329gk.m85043a(this.f76653a);
        }
        if (this.f76653a.getName().equals(WXStreamModule.MODULE_NAME)) {
            return null;
        }
        if (this.f76653a.getName().equals("error")) {
            throw new C24314fw(C24329gk.m85044a(this.f76653a));
        }
        if (this.f76653a.getName().equals("warning")) {
            this.f76653a.next();
            name = this.f76653a.getName();
            str = "multi-login";
        } else {
            name = this.f76653a.getName();
            str = "bind";
        }
        name.equals(str);
        return null;
    }
}
