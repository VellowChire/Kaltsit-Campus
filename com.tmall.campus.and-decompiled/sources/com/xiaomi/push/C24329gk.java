package com.xiaomi.push;

import android.text.TextUtils;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24319ga;
import com.xiaomi.push.C24323ge;
import com.xiaomi.push.C24325gg;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.C24472bf;
import com.xiaomi.push.service.C24504f;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.xiaomi.push.gk */
/* JADX INFO: loaded from: classes8.dex */
public class C24329gk {

    /* JADX INFO: renamed from: a */
    public static XmlPullParser f76822a;

    /* JADX INFO: renamed from: a */
    public static C24317fz m85040a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM85035a = C24328gj.m85034a().m85035a("all", "xm:chat");
        if (objM85035a == null || !(objM85035a instanceof C24504f)) {
            return null;
        }
        return ((C24504f) objM85035a).m86235b(xmlPullParser);
    }

    /* JADX INFO: renamed from: a */
    public static C24319ga m85041a(XmlPullParser xmlPullParser, AbstractC24303fl abstractC24303fl) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        C24319ga.a aVarM84982a = C24319ga.a.m84982a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        C24319ga c24331gm = null;
        C24325gg c24325ggM85045a = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    c24325ggM85045a = m85045a(xmlPullParser);
                } else {
                    c24331gm = new C24319ga();
                    c24331gm.m85010a(m85040a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (c24331gm == null) {
            if (C24319ga.a.f76735a == aVarM84982a || C24319ga.a.f76736b == aVarM84982a) {
                C24330gl c24330gl = new C24330gl();
                c24330gl.m85015k(attributeValue);
                c24330gl.m85019m(attributeValue3);
                c24330gl.m85021n(attributeValue2);
                c24330gl.m84979a(C24319ga.a.f76738d);
                c24330gl.m85017l(attributeValue4);
                c24330gl.m85011a(new C24325gg(C24325gg.a.f76798e));
                abstractC24303fl.mo84870a(c24330gl);
                AbstractC24090b.m83718d("iq usage error. send packet in packet parser.");
                return null;
            }
            c24331gm = new C24331gm();
        }
        c24331gm.m85015k(attributeValue);
        c24331gm.m85019m(attributeValue2);
        c24331gm.m85017l(attributeValue4);
        c24331gm.m85021n(attributeValue3);
        c24331gm.m84979a(aVarM84982a);
        c24331gm.m85011a(c24325ggM85045a);
        c24331gm.m84980a(map);
        return c24331gm;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC24321gc m85042a(XmlPullParser xmlPullParser) throws XmlPullParserException, C24314fw, IOException {
        String attributeValue;
        boolean z = false;
        String strNextText = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", "s"))) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            C24462aw.b bVarM86126a = C24462aw.m86124a().m86126a(attributeValue2, attributeValue5);
            if (bVarM86126a == null) {
                bVarM86126a = C24462aw.m86124a().m86126a(attributeValue2, attributeValue4);
            }
            if (bVarM86126a == null) {
                throw new C24314fw("the channel id is wrong while receiving a encrypted message");
            }
            AbstractC24321gc abstractC24321gcM85042a = null;
            while (!z) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if (!"s".equals(xmlPullParser.getName())) {
                        throw new C24314fw("error while receiving a encrypted message with wrong format");
                    }
                    if (xmlPullParser.next() != 4) {
                        throw new C24314fw("error while receiving a encrypted message with wrong format");
                    }
                    String text = xmlPullParser.getText();
                    if ("5".equals(attributeValue2) || "6".equals(attributeValue2)) {
                        C24320gb c24320gb = new C24320gb();
                        c24320gb.m85017l(attributeValue2);
                        c24320gb.m84988b(true);
                        c24320gb.m85021n(attributeValue4);
                        c24320gb.m85019m(attributeValue5);
                        c24320gb.m85015k(attributeValue3);
                        c24320gb.m84996f(attributeValue6);
                        C24317fz c24317fz = new C24317fz("s", null, null, null);
                        c24317fz.m84955a(text);
                        c24320gb.m85010a(c24317fz);
                        return c24320gb;
                    }
                    m85047a(C24472bf.m86166a(C24472bf.m86165a(bVarM86126a.f77964h, attributeValue3), text));
                    f76822a.next();
                    abstractC24321gcM85042a = m85042a(f76822a);
                } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                    z = true;
                }
            }
            if (abstractC24321gcM85042a != null) {
                return abstractC24321gcM85042a;
            }
            throw new C24314fw("error while receiving a encrypted message with wrong format");
        }
        C24320gb c24320gb2 = new C24320gb();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        c24320gb2.m85015k(attributeValue7);
        c24320gb2.m85019m(xmlPullParser.getAttributeValue("", "to"));
        c24320gb2.m85021n(xmlPullParser.getAttributeValue("", "from"));
        c24320gb2.m85017l(xmlPullParser.getAttributeValue("", "chid"));
        c24320gb2.m84983a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                c24320gb2.m84987b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                c24320gb2.m84990c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                c24320gb2.m84992d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                c24320gb2.m84994e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        c24320gb2.m84985a(!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase("true"));
        c24320gb2.m84996f(xmlPullParser.getAttributeValue("", "type"));
        String strM85048b = m85048b(xmlPullParser);
        if (strM85048b == null || "".equals(strM85048b.trim())) {
            AbstractC24321gc.m85004q();
        } else {
            c24320gb2.m85002j(strM85048b);
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    m85048b(xmlPullParser);
                    c24320gb2.m84998g(m85046a(xmlPullParser));
                } else if (name.equals(AgooConstants.MESSAGE_BODY)) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM85046a = m85046a(xmlPullParser);
                    if (TextUtils.isEmpty(attributeValue12)) {
                        c24320gb2.m85000h(strM85046a);
                    } else {
                        c24320gb2.m84984a(strM85046a, attributeValue12);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    c24320gb2.m85011a(m85045a(xmlPullParser));
                } else {
                    c24320gb2.m85010a(m85040a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                z = true;
            }
        }
        c24320gb2.m85001i(strNextText);
        return c24320gb2;
    }

    /* JADX INFO: renamed from: a */
    public static C24323ge m85043a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C24323ge.b bVarValueOf = C24323ge.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = C24323ge.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type " + attributeValue);
            }
        }
        C24323ge c24323ge = new C24323ge(bVarValueOf);
        c24323ge.m85019m(xmlPullParser.getAttributeValue("", "to"));
        c24323ge.m85021n(xmlPullParser.getAttributeValue("", "from"));
        c24323ge.m85017l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        c24323ge.m85015k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    c24323ge.m85028a(xmlPullParser.nextText());
                } else if (name.equals(RemoteMessageConst.Notification.PRIORITY)) {
                    try {
                        c24323ge.m85025a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        c24323ge.m85025a(0);
                    }
                } else if (name.equals("show")) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        c24323ge.m85026a(C24323ge.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println("Found invalid presence mode " + strNextText);
                    }
                } else if (name.equals("error")) {
                    c24323ge.m85011a(m85045a(xmlPullParser));
                } else {
                    c24323ge.m85010a(m85040a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return c24323ge;
    }

    /* JADX INFO: renamed from: a */
    public static C24324gf m85044a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C24324gf c24324gf = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                c24324gf = new C24324gf(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return c24324gf;
    }

    /* JADX INFO: renamed from: a */
    public static C24325gg m85045a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        String attributeValue = BiddingConst.ADN_ID.OTHER;
        boolean z = false;
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                attributeValue3 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals("reason")) {
                attributeValue2 = xmlPullParser.getAttributeValue("", "reason");
            }
        }
        String str = null;
        String strNextText = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(m85040a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z = true;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        return new C24325gg(Integer.parseInt(attributeValue), attributeValue3 == null ? EventBusEnum.ResultType.RESULT_CANCEL : attributeValue3, attributeValue2, str, strNextText, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static String m85046a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String str = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85047a(byte[] bArr) throws XmlPullParserException {
        if (f76822a == null) {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                f76822a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        f76822a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static String m85048b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
