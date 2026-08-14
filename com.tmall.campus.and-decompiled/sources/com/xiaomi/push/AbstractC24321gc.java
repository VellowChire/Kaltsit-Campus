package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.xiaomi.push.gc */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24321gc {

    /* JADX INFO: renamed from: a */
    public static long f76754a;

    /* JADX INFO: renamed from: a */
    public static final DateFormat f76756a;

    /* JADX INFO: renamed from: c */
    public static String f76758c;

    /* JADX INFO: renamed from: a */
    public C24325gg f76759a;

    /* JADX INFO: renamed from: a */
    public List<C24317fz> f76760a;

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f76761a;

    /* JADX INFO: renamed from: d */
    public String f76762d;

    /* JADX INFO: renamed from: e */
    public String f76763e;

    /* JADX INFO: renamed from: f */
    public String f76764f;

    /* JADX INFO: renamed from: g */
    public String f76765g;

    /* JADX INFO: renamed from: h */
    public String f76766h;

    /* JADX INFO: renamed from: i */
    public String f76767i;

    /* JADX INFO: renamed from: a */
    public static final String f76755a = Locale.getDefault().getLanguage().toLowerCase();

    /* JADX INFO: renamed from: b */
    public static String f76757b = null;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f76756a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(AtomString.ATOM_EXT_UTC));
        f76758c = C24332gn.m85049a(5) + "-";
        f76754a = 0L;
    }

    public AbstractC24321gc() {
        this.f76762d = f76757b;
        this.f76763e = null;
        this.f76764f = null;
        this.f76765g = null;
        this.f76766h = null;
        this.f76767i = null;
        this.f76760a = new CopyOnWriteArrayList();
        this.f76761a = new HashMap();
        this.f76759a = null;
    }

    public AbstractC24321gc(Bundle bundle) {
        this.f76762d = f76757b;
        this.f76763e = null;
        this.f76764f = null;
        this.f76765g = null;
        this.f76766h = null;
        this.f76767i = null;
        this.f76760a = new CopyOnWriteArrayList();
        this.f76761a = new HashMap();
        this.f76759a = null;
        this.f76764f = bundle.getString("ext_to");
        this.f76765g = bundle.getString("ext_from");
        this.f76766h = bundle.getString("ext_chid");
        this.f76763e = bundle.getString("ext_pkt_id");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f76760a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                C24317fz c24317fzM84948a = C24317fz.m84948a((Bundle) parcelable);
                if (c24317fzM84948a != null) {
                    this.f76760a.add(c24317fzM84948a);
                }
            }
        }
        Bundle bundle2 = bundle.getBundle("ext_ERROR");
        if (bundle2 != null) {
            this.f76759a = new C24325gg(bundle2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static synchronized String m85003i() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(f76758c);
        long j = f76754a;
        f76754a = 1 + j;
        sb.append(Long.toString(j));
        return sb.toString();
    }

    /* JADX INFO: renamed from: q */
    public static String m85004q() {
        return f76755a;
    }

    /* JADX INFO: renamed from: a */
    public Bundle mo84976a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f76762d)) {
            bundle.putString("ext_ns", this.f76762d);
        }
        if (!TextUtils.isEmpty(this.f76765g)) {
            bundle.putString("ext_from", this.f76765g);
        }
        if (!TextUtils.isEmpty(this.f76764f)) {
            bundle.putString("ext_to", this.f76764f);
        }
        if (!TextUtils.isEmpty(this.f76763e)) {
            bundle.putString("ext_pkt_id", this.f76763e);
        }
        if (!TextUtils.isEmpty(this.f76766h)) {
            bundle.putString("ext_chid", this.f76766h);
        }
        C24325gg c24325gg = this.f76759a;
        if (c24325gg != null) {
            bundle.putBundle("ext_ERROR", c24325gg.m85029a());
        }
        List<C24317fz> list = this.f76760a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            Iterator<C24317fz> it = this.f76760a.iterator();
            int i = 0;
            while (it.hasNext()) {
                Bundle bundleM84951a = it.next().m84951a();
                if (bundleM84951a != null) {
                    bundleArr[i] = bundleM84951a;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public C24317fz m85005a(String str) {
        return m85006a(str, null);
    }

    /* JADX INFO: renamed from: a */
    public C24317fz m85006a(String str, String str2) {
        for (C24317fz c24317fz : this.f76760a) {
            if (str2 == null || str2.equals(c24317fz.m84956b())) {
                if (str.equals(c24317fz.m84953a())) {
                    return c24317fz;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C24325gg m85007a() {
        return this.f76759a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized Object m85008a(String str) {
        Map<String, Object> map = this.f76761a;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo84978a();

    /* JADX INFO: renamed from: a */
    public synchronized Collection<C24317fz> m85009a() {
        if (this.f76760a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList(this.f76760a));
    }

    /* JADX INFO: renamed from: a */
    public void m85010a(C24317fz c24317fz) {
        this.f76760a.add(c24317fz);
    }

    /* JADX INFO: renamed from: a */
    public void m85011a(C24325gg c24325gg) {
        this.f76759a = c24325gg;
    }

    /* JADX INFO: renamed from: b */
    public synchronized Collection<String> m85012b() {
        if (this.f76761a == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(new HashSet(this.f76761a.keySet()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC24321gc abstractC24321gc = (AbstractC24321gc) obj;
        C24325gg c24325gg = this.f76759a;
        if (c24325gg == null ? abstractC24321gc.f76759a != null : !c24325gg.equals(abstractC24321gc.f76759a)) {
            return false;
        }
        String str = this.f76765g;
        if (str == null ? abstractC24321gc.f76765g != null : !str.equals(abstractC24321gc.f76765g)) {
            return false;
        }
        if (!this.f76760a.equals(abstractC24321gc.f76760a)) {
            return false;
        }
        String str2 = this.f76763e;
        if (str2 == null ? abstractC24321gc.f76763e != null : !str2.equals(abstractC24321gc.f76763e)) {
            return false;
        }
        String str3 = this.f76766h;
        if (str3 == null ? abstractC24321gc.f76766h != null : !str3.equals(abstractC24321gc.f76766h)) {
            return false;
        }
        Map<String, Object> map = this.f76761a;
        if (map == null ? abstractC24321gc.f76761a != null : !map.equals(abstractC24321gc.f76761a)) {
            return false;
        }
        String str4 = this.f76764f;
        if (str4 == null ? abstractC24321gc.f76764f != null : !str4.equals(abstractC24321gc.f76764f)) {
            return false;
        }
        String str5 = this.f76762d;
        String str6 = abstractC24321gc.f76762d;
        if (str5 != null) {
            if (str5.equals(str6)) {
                return true;
            }
        } else if (str6 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f76762d;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f76763e;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76764f;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f76765g;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f76766h;
        int iHashCode5 = (((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f76760a.hashCode()) * 31) + this.f76761a.hashCode()) * 31;
        C24325gg c24325gg = this.f76759a;
        return iHashCode5 + (c24325gg != null ? c24325gg.hashCode() : 0);
    }

    /* JADX INFO: renamed from: j */
    public String m85013j() {
        if ("ID_NOT_AVAILABLE".equals(this.f76763e)) {
            return null;
        }
        if (this.f76763e == null) {
            this.f76763e = m85003i();
        }
        return this.f76763e;
    }

    /* JADX INFO: renamed from: k */
    public String m85014k() {
        return this.f76766h;
    }

    /* JADX INFO: renamed from: k */
    public void m85015k(String str) {
        this.f76763e = str;
    }

    /* JADX INFO: renamed from: l */
    public String m85016l() {
        return this.f76764f;
    }

    /* JADX INFO: renamed from: l */
    public void m85017l(String str) {
        this.f76766h = str;
    }

    /* JADX INFO: renamed from: m */
    public String m85018m() {
        return this.f76765g;
    }

    /* JADX INFO: renamed from: m */
    public void m85019m(String str) {
        this.f76764f = str;
    }

    /* JADX INFO: renamed from: n */
    public String m85020n() {
        return this.f76767i;
    }

    /* JADX INFO: renamed from: n */
    public void m85021n(String str) {
        this.f76765g = str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:36|(2:92|37)|(6:94|38|84|39|90|40)|88|41|100|61) */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113 A[SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String m85022o() {
        StringBuilder sb;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        Exception e;
        String str;
        try {
            sb = new StringBuilder();
            Iterator<C24317fz> it = m85009a().iterator();
            while (it.hasNext()) {
                sb.append(it.next().mo84958d());
            }
            Map<String, Object> map = this.f76761a;
            if (map != null && !map.isEmpty()) {
                sb.append("<properties xmlns=\"http://www.jivesoftware.com/xmlns/xmpp/properties\">");
                for (String str2 : m85012b()) {
                    Object objM85008a = m85008a(str2);
                    sb.append("<property>");
                    sb.append("<name>");
                    sb.append(C24332gn.m85050a(str2));
                    sb.append("</name>");
                    sb.append("<value type=\"");
                    if (objM85008a instanceof Integer) {
                        sb.append("integer\">");
                        sb.append(objM85008a);
                        str = "</value>";
                    } else if (objM85008a instanceof Long) {
                        sb.append("long\">");
                        sb.append(objM85008a);
                        str = "</value>";
                    } else if (objM85008a instanceof Float) {
                        sb.append("float\">");
                        sb.append(objM85008a);
                        str = "</value>";
                    } else if (objM85008a instanceof Double) {
                        sb.append("double\">");
                        sb.append(objM85008a);
                        str = "</value>";
                    } else if (objM85008a instanceof Boolean) {
                        sb.append("boolean\">");
                        sb.append(objM85008a);
                        str = "</value>";
                    } else if (objM85008a instanceof String) {
                        sb.append("string\">");
                        sb.append(C24332gn.m85050a((String) objM85008a));
                        str = "</value>";
                    } else {
                        ObjectOutputStream objectOutputStream2 = null;
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (Exception e2) {
                            e = e2;
                            byteArrayOutputStream = null;
                            objectOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream = null;
                        }
                        try {
                            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            try {
                                try {
                                    objectOutputStream.writeObject(objM85008a);
                                    sb.append("java-object\">");
                                    sb.append(C24332gn.m85052a(byteArrayOutputStream.toByteArray()));
                                    sb.append("</value>");
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    objectOutputStream2 = objectOutputStream;
                                    if (objectOutputStream2 != null) {
                                        try {
                                            objectOutputStream2.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (byteArrayOutputStream == null) {
                                        throw th;
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th;
                                    } catch (Exception unused3) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                                if (objectOutputStream != null) {
                                    try {
                                        objectOutputStream.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                }
                                sb.append("</property>");
                            }
                        } catch (Exception e4) {
                            e = e4;
                            objectOutputStream = null;
                            e = e;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            sb.append("</property>");
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        byteArrayOutputStream.close();
                        sb.append("</property>");
                    }
                    sb.append(str);
                    sb.append("</property>");
                }
                sb.append("</properties>");
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public void m85023o(String str) {
        this.f76767i = str;
    }

    /* JADX INFO: renamed from: p */
    public String m85024p() {
        return this.f76762d;
    }
}
