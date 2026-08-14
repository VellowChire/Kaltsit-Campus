package com.byazt.p596px;

import android.util.Xml;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p505ln.C8826qa;
import com.byazt.p613qr.InterfaceC9651a;
import com.byazt.p613qr.InterfaceC9654vf;
import com.byazt.p653si.C9932a;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: renamed from: com.byazt.px.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 706, 80})
public class C9538w implements InterfaceC9651a, InterfaceC9654vf {

    /* JADX INFO: renamed from: a */
    public final boolean f42845a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9952t f42846vf;

    public C9538w(InterfaceC9952t interfaceC9952t) {
        this.f42846vf = interfaceC9952t;
        this.f42845a = false;
    }

    public C9538w(InterfaceC9952t interfaceC9952t, boolean z) {
        this.f42846vf = interfaceC9952t;
        this.f42845a = z;
    }

    @Override // com.byazt.p613qr.InterfaceC9654vf
    /* JADX INFO: renamed from: vf */
    public Map<String, Object> mo45685vf(File file) throws Throwable {
        FileInputStream fileInputStream;
        HashMap map = new HashMap();
        if (!file.exists()) {
            return map;
        }
        if (!file.canRead()) {
            C8826qa.m41121a("XmlSimpleReader", "can't read file " + file);
            return map;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException unused) {
            }
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if ("string".equals(name) || IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL.equals(name) || "long".equals(name) || TypedValues.Custom.S_FLOAT.equals(name) || "boolean".equals(name) || "set".equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                            Object objM45714vf = m45714vf(xmlPullParserNewPullParser, name);
                            if (attributeValue != null && objM45714vf != null) {
                                map.put(attributeValue, objM45714vf);
                            }
                        }
                    }
                }
                fileInputStream.close();
            } catch (Exception unused2) {
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                return new C9932a().m47920vf(map, this.f42846vf, this.f42845a);
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        return new C9932a().m47920vf(map, this.f42846vf, this.f42845a);
    }

    /* JADX INFO: renamed from: vf */
    private Object m45714vf(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        str.hashCode();
        switch (str) {
            case "string":
                return xmlPullParser.nextText();
            case "int":
                return Integer.valueOf(Integer.parseInt(xmlPullParser.getAttributeValue(null, "value")));
            case "set":
                return m45716vf(xmlPullParser);
            case "long":
                return Long.valueOf(Long.parseLong(xmlPullParser.getAttributeValue(null, "value")));
            case "boolean":
                return Boolean.valueOf(Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, "value")));
            case "float":
                return Float.valueOf(Float.parseFloat(xmlPullParser.getAttributeValue(null, "value")));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private Set<String> m45716vf(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        HashSet hashSet = new HashSet();
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 3 && "set".equals(xmlPullParser.getName())) {
                return hashSet;
            }
            if (eventType == 2 && "string".equals(xmlPullParser.getName())) {
                hashSet.add(xmlPullParser.nextText());
            }
            eventType = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45722vf(String str, Object obj, XmlSerializer xmlSerializer) throws IOException {
        if (obj instanceof String) {
            xmlSerializer.startTag(null, "string");
            xmlSerializer.attribute(null, "name", str);
            xmlSerializer.text(m45715vf((String) obj));
            xmlSerializer.endTag(null, "string");
            return;
        }
        if (obj instanceof Integer) {
            m45720vf(str, (Integer) obj, xmlSerializer);
            return;
        }
        if (obj instanceof Long) {
            m45721vf(str, (Long) obj, xmlSerializer);
            return;
        }
        if (obj instanceof Float) {
            m45719vf(str, (Float) obj, xmlSerializer);
            return;
        }
        if (obj instanceof Double) {
            m45718vf(str, (Double) obj, xmlSerializer);
        } else if (obj instanceof Boolean) {
            m45717vf(str, (Boolean) obj, xmlSerializer);
        } else if (obj instanceof Set) {
            m45723vf(str, (Set<String>) obj, xmlSerializer);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45720vf(String str, Integer num, XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL);
        xmlSerializer.attribute(null, "name", str);
        xmlSerializer.attribute(null, "value", Integer.toString(num.intValue()));
        xmlSerializer.endTag(null, IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL);
    }

    /* JADX INFO: renamed from: vf */
    private void m45721vf(String str, Long l, XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "long");
        xmlSerializer.attribute(null, "name", str);
        xmlSerializer.attribute(null, "value", Long.toString(l.longValue()));
        xmlSerializer.endTag(null, "long");
    }

    /* JADX INFO: renamed from: vf */
    private void m45719vf(String str, Float f, XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, TypedValues.Custom.S_FLOAT);
        xmlSerializer.attribute(null, "name", str);
        xmlSerializer.attribute(null, "value", Float.toString(f.floatValue()));
        xmlSerializer.endTag(null, TypedValues.Custom.S_FLOAT);
    }

    /* JADX INFO: renamed from: vf */
    private void m45718vf(String str, Double d, XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "double");
        xmlSerializer.attribute(null, "name", str);
        xmlSerializer.attribute(null, "value", Double.toString(d.doubleValue()));
        xmlSerializer.endTag(null, "double");
    }

    /* JADX INFO: renamed from: vf */
    private void m45717vf(String str, Boolean bool, XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "boolean");
        xmlSerializer.attribute(null, "name", str);
        xmlSerializer.attribute(null, "value", Boolean.toString(bool.booleanValue()));
        xmlSerializer.endTag(null, "boolean");
    }

    /* JADX INFO: renamed from: vf */
    private void m45723vf(String str, Set<String> set, XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "set");
        xmlSerializer.attribute(null, "name", str);
        for (String str2 : set) {
            xmlSerializer.startTag(null, "string");
            xmlSerializer.text(m45715vf(str2));
            xmlSerializer.endTag(null, "string");
        }
        xmlSerializer.endTag(null, "set");
    }

    @Override // com.byazt.p613qr.InterfaceC9651a
    /* JADX INFO: renamed from: vf */
    public void mo45686vf(Map<String, Object> map, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        Map<String, Object> mapM47919a = new C9932a().m47919a(map, this.f42846vf, this.f42845a);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            xmlSerializerNewSerializer.setOutput(fileOutputStream, SymbolExpUtil.CHARSET_UTF8);
            xmlSerializerNewSerializer.startDocument(null, Boolean.TRUE);
            xmlSerializerNewSerializer.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
            xmlSerializerNewSerializer.startTag(null, AtomString.ATOM_EXT_map);
            for (String str : mapM47919a.keySet()) {
                if (str != null) {
                    m45722vf(str, mapM47919a.get(str), xmlSerializerNewSerializer);
                }
            }
            xmlSerializerNewSerializer.endTag(null, AtomString.ATOM_EXT_map);
            xmlSerializerNewSerializer.endDocument();
            try {
                fileOutputStream.close();
            } catch (Exception unused2) {
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            C8826qa.m41122a("XmlSimpleReader", "write file exception ", e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m45715vf(String str) {
        int i;
        StringBuilder sb = null;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if ((cCharAt < ' ' || cCharAt > 55295) && !((cCharAt >= 57344 && cCharAt <= 65533) || cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r')) {
                if (sb == null) {
                    sb = new StringBuilder();
                    if (i2 > 0) {
                        sb.append(str.substring(0, i2));
                    }
                }
                if (cCharAt == '\"') {
                    sb.append("&quot;");
                } else if (cCharAt == '<') {
                    sb.append("&lt;");
                } else if (cCharAt == '>') {
                    sb.append("&gt;");
                } else if (cCharAt == '&') {
                    sb.append("&amp;");
                } else if (cCharAt == '\'') {
                    sb.append("&apos;");
                } else if (Character.isHighSurrogate(cCharAt) && (i = i2 + 1) < length) {
                    char cCharAt2 = str.charAt(i);
                    if (Character.isLowSurrogate(cCharAt2)) {
                        sb.append(cCharAt);
                        sb.append(cCharAt2);
                        i2 = i;
                    }
                } else {
                    sb.append("&#");
                    sb.append((int) cCharAt);
                    sb.append(";");
                }
            } else if (sb != null) {
                sb.append(cCharAt);
            }
            i2++;
        }
        return sb != null ? sb.toString() : str;
    }
}
