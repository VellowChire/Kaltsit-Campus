package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.amap.api.maps.model.LatLng;
import java.lang.ref.WeakReference;
import java.util.Hashtable;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.dl */
/* JADX INFO: compiled from: InfoCollectUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3896dl {

    /* JADX INFO: renamed from: a */
    public static boolean f6291a = false;

    /* JADX INFO: renamed from: d */
    public static volatile C3896dl f6292d;

    /* JADX INFO: renamed from: b */
    public Hashtable<String, String> f6293b = new Hashtable<>();

    /* JADX INFO: renamed from: c */
    public WeakReference<Context> f6294c = null;

    /* JADX INFO: renamed from: a */
    public static C3896dl m3845a() {
        if (f6292d == null) {
            synchronized (C3896dl.class) {
                try {
                    if (f6292d == null) {
                        f6292d = new C3896dl();
                    }
                } finally {
                }
            }
        }
        return f6292d;
    }

    /* JADX INFO: renamed from: b */
    public static void m3847b() {
        if (f6292d != null) {
            if (f6292d.f6293b != null && f6292d.f6293b.size() > 0) {
                synchronized (f6292d.f6293b) {
                    try {
                        f6292d.m3852d();
                        if (f6292d.f6294c != null) {
                            f6292d.f6294c.clear();
                        }
                    } finally {
                    }
                }
            }
            f6292d = null;
        }
        m3846a(false);
    }

    /* JADX INFO: renamed from: a */
    public static void m3846a(boolean z) {
        f6291a = z;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m3848c() {
        return f6291a;
    }

    /* JADX INFO: renamed from: a */
    public final void m3849a(Context context) {
        if (context != null) {
            this.f6294c = new WeakReference<>(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3850a(LatLng latLng, String str, String str2) {
        if (!f6291a) {
            this.f6293b.clear();
            return;
        }
        if (latLng == null || TextUtils.isEmpty(str)) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        stringBuffer.append("\"lon\":");
        stringBuffer.append(latLng.longitude);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append("\"lat\":");
        stringBuffer.append(latLng.latitude);
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append("\"title\":\"");
        stringBuffer.append(str);
        stringBuffer.append("\",");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        stringBuffer.append("\"snippet\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\"");
        stringBuffer.append(C3781i.f5608d);
        m3851a(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: a */
    public final void m3851a(String str) {
        Hashtable<String, String> hashtable;
        if (str == null || (hashtable = this.f6293b) == null) {
            return;
        }
        synchronized (hashtable) {
            try {
                String strM4467b = C3952fn.m4467b(str);
                Hashtable<String, String> hashtable2 = this.f6293b;
                if (hashtable2 != null && !hashtable2.contains(strM4467b)) {
                    this.f6293b.put(strM4467b, str);
                }
                if (m3853e()) {
                    m3852d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3852d() {
        WeakReference<Context> weakReference;
        if (!f6291a) {
            this.f6293b.clear();
            return;
        }
        if (this.f6293b != null) {
            StringBuffer stringBuffer = new StringBuffer();
            int size = this.f6293b.size();
            if (size > 0) {
                stringBuffer.append("[");
                Iterator<String> it = this.f6293b.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    i++;
                    stringBuffer.append(it.next());
                    if (i < size) {
                        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                }
                stringBuffer.append("]");
                String string = stringBuffer.toString();
                if (!TextUtils.isEmpty(string) && (weakReference = this.f6294c) != null && weakReference.get() != null) {
                    C4025if.m5077a(string, this.f6294c.get());
                }
            }
            this.f6293b.clear();
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3853e() {
        Hashtable<String, String> hashtable = this.f6293b;
        return hashtable != null && hashtable.size() > 20;
    }
}
