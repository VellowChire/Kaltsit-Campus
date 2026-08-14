package com.xiaomi.push;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: renamed from: com.xiaomi.push.gj */
/* JADX INFO: loaded from: classes8.dex */
public class C24328gj {

    /* JADX INFO: renamed from: a */
    public static C24328gj f76819a;

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f76820a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public Map<String, Object> f76821b = new ConcurrentHashMap();

    public C24328gj() throws Throwable {
        m85037a();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24328gj m85034a() {
        try {
            if (f76819a == null) {
                f76819a = new C24328gj();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f76819a;
    }

    /* JADX INFO: renamed from: a */
    public Object m85035a(String str, String str2) {
        return this.f76820a.get(m85036a(str, str2));
    }

    /* JADX INFO: renamed from: a */
    public final String m85036a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(str);
        sb.append("/>");
        if (str != null) {
            sb.append("<");
            sb.append(str2);
            sb.append("/>");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m85037a() throws Throwable {
        InputStream inputStreamOpenStream;
        Map<String, Object> map;
        Object objNewInstance;
        Map<String, Object> map2;
        Object objNewInstance2;
        try {
            for (ClassLoader classLoader : m85039a()) {
                Enumeration<URL> resources = classLoader.getResources("META-INF/smack.providers");
                while (resources.hasMoreElements()) {
                    try {
                        inputStreamOpenStream = resources.nextElement().openStream();
                        try {
                            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                            xmlPullParserNewPullParser.setInput(inputStreamOpenStream, "UTF-8");
                            int eventType = xmlPullParserNewPullParser.getEventType();
                            do {
                                if (eventType == 2) {
                                    if (xmlPullParserNewPullParser.getName().equals("iqProvider")) {
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText2 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText3 = xmlPullParserNewPullParser.nextText();
                                        String strM85036a = m85036a(strNextText, strNextText2);
                                        if (!this.f76821b.containsKey(strM85036a)) {
                                            try {
                                                Class<?> cls = Class.forName(strNextText3);
                                                if (InterfaceC24326gh.class.isAssignableFrom(cls)) {
                                                    map2 = this.f76821b;
                                                    objNewInstance2 = cls.newInstance();
                                                } else if (C24319ga.class.isAssignableFrom(cls)) {
                                                    map2 = this.f76821b;
                                                    objNewInstance2 = cls;
                                                }
                                                map2.put(strM85036a, objNewInstance2);
                                            } catch (ClassNotFoundException e) {
                                                e = e;
                                                e.printStackTrace();
                                            }
                                        }
                                    } else if (xmlPullParserNewPullParser.getName().equals("extensionProvider")) {
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText4 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText5 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText6 = xmlPullParserNewPullParser.nextText();
                                        String strM85036a2 = m85036a(strNextText4, strNextText5);
                                        if (!this.f76820a.containsKey(strM85036a2)) {
                                            try {
                                                Class<?> cls2 = Class.forName(strNextText6);
                                                if (InterfaceC24327gi.class.isAssignableFrom(cls2)) {
                                                    map = this.f76820a;
                                                    objNewInstance = cls2.newInstance();
                                                } else if (InterfaceC24322gd.class.isAssignableFrom(cls2)) {
                                                    map = this.f76820a;
                                                    objNewInstance = cls2;
                                                }
                                                map.put(strM85036a2, objNewInstance);
                                            } catch (ClassNotFoundException e2) {
                                                e = e2;
                                                e.printStackTrace();
                                            }
                                        }
                                    }
                                }
                                eventType = xmlPullParserNewPullParser.next();
                            } while (eventType != 1);
                            inputStreamOpenStream.close();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                inputStreamOpenStream.close();
                            } catch (Exception unused) {
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamOpenStream = null;
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85038a(String str, String str2, Object obj) {
        if (!(obj instanceof InterfaceC24327gi) && !(obj instanceof Class)) {
            throw new IllegalArgumentException("Provider must be a PacketExtensionProvider or a Class instance.");
        }
        this.f76820a.put(m85036a(str, str2), obj);
    }

    /* JADX INFO: renamed from: a */
    public final ClassLoader[] m85039a() {
        ClassLoader[] classLoaderArr = {C24328gj.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 2; i++) {
            ClassLoader classLoader = classLoaderArr[i];
            if (classLoader != null) {
                arrayList.add(classLoader);
            }
        }
        return (ClassLoader[]) arrayList.toArray(new ClassLoader[arrayList.size()]);
    }
}
