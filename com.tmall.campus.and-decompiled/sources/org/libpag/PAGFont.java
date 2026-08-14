package org.libpag;

import android.content.res.AssetManager;
import android.util.Xml;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.extra.tools.AbstractC25671a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes8.dex */
public class PAGFont {

    /* JADX INFO: renamed from: a */
    private static final Pattern f78558a = Pattern.compile("^[ \\n\\r\\t]+|[ \\n\\r\\t]+$");

    /* JADX INFO: renamed from: b */
    private static boolean f78559b = false;
    public String fontFamily;
    public String fontStyle;

    /* JADX INFO: renamed from: org.libpag.PAGFont$b */
    public static class C25685b {

        /* JADX INFO: renamed from: a */
        String f78560a;

        /* JADX INFO: renamed from: b */
        String f78561b;

        /* JADX INFO: renamed from: c */
        int f78562c;

        /* JADX INFO: renamed from: d */
        int f78563d;

        private C25685b() {
            this.f78560a = "";
            this.f78561b = "";
            this.f78562c = 0;
            this.f78563d = 400;
        }
    }

    static {
        AbstractC25671a.m86683b("pag");
    }

    public PAGFont() {
        this.fontFamily = "";
        this.fontStyle = "";
    }

    private static void RegisterFallbackFonts() {
        if (f78559b) {
            return;
        }
        f78559b = true;
        int i = 0;
        C25685b[] c25685bArrM86717a = new C25685b[0];
        if (new File("/system/etc/fonts.xml").exists()) {
            try {
                c25685bArrM86717a = m86720b();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            try {
                c25685bArrM86717a = m86717a();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C25685b c25685bM86714a = m86714a(c25685bArrM86717a, "zh-Hans");
        if (c25685bM86714a != null) {
            m86715a(c25685bM86714a, arrayList, arrayList2);
        }
        for (C25685b c25685b : c25685bArrM86717a) {
            m86715a(c25685b, arrayList, arrayList2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        int[] iArr = new int[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        SetFallbackFontPaths(strArr, iArr);
    }

    public static native PAGFont RegisterFont(AssetManager assetManager, String str, int i, String str2, String str3);

    public static PAGFont RegisterFont(String str) {
        return RegisterFont(str, 0);
    }

    public static native PAGFont RegisterFont(String str, int i, String str2, String str3);

    private static native PAGFont RegisterFontBytes(byte[] bArr, int i, int i2, String str, String str2);

    private static native void SetFallbackFontPaths(String[] strArr, int[] iArr);

    private static native void UnregisterFont(String str, String str2);

    public static void UnregisterFont(PAGFont pAGFont) {
        UnregisterFont(pAGFont.fontFamily, pAGFont.fontStyle);
    }

    /* JADX INFO: renamed from: a */
    private static C25685b[] m86718a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("family")) {
                    m86716a(xmlPullParser, arrayList);
                } else {
                    m86723d(xmlPullParser);
                }
            }
        }
        C25685b[] c25685bArr = new C25685b[arrayList.size()];
        arrayList.toArray(c25685bArr);
        return c25685bArr;
    }

    /* JADX INFO: renamed from: b */
    private static C25685b[] m86720b() throws IOException {
        C25685b[] c25685bArr = new C25685b[0];
        try {
            FileInputStream fileInputStream = new FileInputStream("/system/etc/fonts.xml");
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                xmlPullParserNewPullParser.nextTag();
                return m86718a(xmlPullParserNewPullParser);
            } finally {
                fileInputStream.close();
            }
        } catch (IOException unused) {
            return c25685bArr;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C25685b m86722c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        C25685b c25685b = new C25685b();
        String attributeValue = xmlPullParser.getAttributeValue(null, "index");
        c25685b.f78562c = attributeValue == null ? 0 : Integer.parseInt(attributeValue);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "weight");
        c25685b.f78563d = attributeValue2 == null ? 400 : Integer.parseInt(attributeValue2);
        StringBuilder sb = new StringBuilder();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 4) {
                sb.append(xmlPullParser.getText());
            }
            if (xmlPullParser.getEventType() == 2) {
                m86723d(xmlPullParser);
            }
        }
        c25685b.f78561b = "/system/fonts/" + f78558a.matcher(sb).replaceAll("");
        return c25685b;
    }

    /* JADX INFO: renamed from: d */
    private static void m86723d(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i = 1;
        while (i > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static PAGFont RegisterFont(AssetManager assetManager, String str) {
        return RegisterFont(assetManager, str, 0);
    }

    public static PAGFont RegisterFont(AssetManager assetManager, String str, int i) {
        return RegisterFont(assetManager, str, i, "", "");
    }

    public static PAGFont RegisterFont(String str, int i) {
        return RegisterFont(str, i, "", "");
    }

    /* JADX INFO: renamed from: b */
    private static C25685b[] m86721b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("family")) {
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (xmlPullParser.getName().equals("fileset")) {
                                m86719b(xmlPullParser, arrayList);
                            } else {
                                m86723d(xmlPullParser);
                            }
                        }
                    }
                } else {
                    m86723d(xmlPullParser);
                }
            }
        }
        C25685b[] c25685bArr = new C25685b[arrayList.size()];
        arrayList.toArray(c25685bArr);
        return c25685bArr;
    }

    /* JADX INFO: renamed from: a */
    private static void m86716a(XmlPullParser xmlPullParser, ArrayList arrayList) throws XmlPullParserException, IOException {
        C25685b c25685b = null;
        xmlPullParser.getAttributeValue(null, "name");
        String attributeValue = xmlPullParser.getAttributeValue(null, "lang");
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals(AtomString.ATOM_EXT_font)) {
                    arrayList2.add(m86722c(xmlPullParser));
                } else {
                    m86723d(xmlPullParser);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C25685b c25685b2 = (C25685b) it.next();
            if (c25685b2.f78563d == 400) {
                c25685b = c25685b2;
                break;
            }
        }
        if (c25685b == null) {
            c25685b = (C25685b) arrayList2.get(0);
        }
        if (c25685b.f78561b.isEmpty()) {
            return;
        }
        if (attributeValue == null) {
            attributeValue = "";
        }
        c25685b.f78560a = attributeValue;
        arrayList.add(c25685b);
    }

    public PAGFont(String str, String str2) {
        this.fontFamily = str;
        this.fontStyle = str2;
    }

    /* JADX INFO: renamed from: b */
    private static void m86719b(XmlPullParser xmlPullParser, ArrayList arrayList) throws XmlPullParserException, IOException {
        C25685b c25685b;
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals(FileSchemeHandler.SCHEME)) {
                    arrayList2.add(m86722c(xmlPullParser));
                } else {
                    m86723d(xmlPullParser);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                c25685b = null;
                break;
            } else {
                c25685b = (C25685b) it.next();
                if (c25685b.f78563d == 400) {
                    break;
                }
            }
        }
        if (c25685b == null) {
            c25685b = (C25685b) arrayList2.get(0);
        }
        if (c25685b.f78561b.isEmpty()) {
            return;
        }
        arrayList.add(c25685b);
    }

    /* JADX INFO: renamed from: a */
    private static C25685b[] m86717a() throws IOException {
        C25685b[] c25685bArr = new C25685b[0];
        try {
            FileInputStream fileInputStream = new FileInputStream("/system/etc/fallback_fonts.xml");
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, null);
                xmlPullParserNewPullParser.nextTag();
                return m86721b(xmlPullParserNewPullParser);
            } finally {
                fileInputStream.close();
            }
        } catch (IOException unused) {
            return c25685bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C25685b m86714a(C25685b[] c25685bArr, String str) {
        String lowerCase = str.toLowerCase();
        for (C25685b c25685b : c25685bArr) {
            if (c25685b.f78560a.toLowerCase().equals(lowerCase)) {
                return c25685b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m86715a(C25685b c25685b, ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.contains(c25685b.f78561b) && new File(c25685b.f78561b).exists()) {
            arrayList.add(c25685b.f78561b);
            arrayList2.add(Integer.valueOf(c25685b.f78562c));
        }
    }
}
