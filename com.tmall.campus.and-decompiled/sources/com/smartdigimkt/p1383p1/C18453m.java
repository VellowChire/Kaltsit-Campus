package com.smartdigimkt.p1383p1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19253q;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.p1.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18453m {

    /* JADX INFO: renamed from: p */
    public static volatile C18453m f68215p;

    /* JADX INFO: renamed from: d */
    public volatile String f68219d;

    /* JADX INFO: renamed from: e */
    public volatile String f68220e;

    /* JADX INFO: renamed from: f */
    public volatile String f68221f;

    /* JADX INFO: renamed from: g */
    public volatile String f68222g;

    /* JADX INFO: renamed from: h */
    public File f68223h;

    /* JADX INFO: renamed from: a */
    public final String f68216a = C18453m.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final String f68217b = AbstractC19240d.m78247a("aHR0cHM6Ly9kMnExeTd0aXIyODF4Ni5jbG91ZGZyb250Lm5ldC9vbXNkay9vbXNka192MS41LjIuanM=");

    /* JADX INFO: renamed from: c */
    public final String f68218c = AbstractC19240d.m78247a("aHR0cHM6Ly9kMnExeTd0aXIyODF4Ni5jbG91ZGZyb250Lm5ldC9vbXNkay9vbXNka193ZWJ2aWV3X2luamVjdGlvbl9jb250ZW50LnR4dA==");

    /* JADX INFO: renamed from: i */
    public boolean f68224i = false;

    /* JADX INFO: renamed from: j */
    public boolean f68225j = false;

    /* JADX INFO: renamed from: k */
    public final Object f68226k = new Object();

    /* JADX INFO: renamed from: l */
    public String f68227l = "";

    /* JADX INFO: renamed from: m */
    public String f68228m = "";

    /* JADX INFO: renamed from: n */
    public String f68229n = "";

    /* JADX INFO: renamed from: o */
    public String f68230o = "";

    /* JADX INFO: renamed from: a */
    public static void m77419a(C18453m c18453m, Context context) {
        synchronized (c18453m) {
            if (context == null) {
                try {
                    context = C19229g.m78213f().m78225d();
                } catch (Throwable th) {
                    throw th;
                }
            }
            c18453m.f68229n = AbstractC19261y.m78366b(context, "sdm_adx_rp_sdk", "omsdk_webview_injection_content_url");
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77421b() {
        String str;
        if (this.f68224i) {
            return false;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a == null || c19181aM78058a.f70662f) {
            C19229g.m78213f().getClass();
        } else if (C19111d.m78055c().m78058a().f70647R == 1) {
            String str2 = c19181aM78058a.f70662f ? "" : c19181aM78058a.f70648S;
            if (TextUtils.isEmpty(str2)) {
                str2 = this.f68217b;
            }
            if (TextUtils.isEmpty(str2) || TextUtils.equals(this.f68228m, str2)) {
                return false;
            }
            synchronized (this) {
                str = this.f68227l;
            }
            if (TextUtils.isEmpty(str) || !TextUtils.equals(str, str2)) {
                this.f68219d = str2;
                return true;
            }
            if (TextUtils.isEmpty(this.f68220e)) {
                this.f68220e = m77420a("omsdk_sdk_js.txt");
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m77422c() {
        String str;
        if (this.f68225j) {
            return false;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a == null || c19181aM78058a.f70662f) {
            C19229g.m78213f().getClass();
        } else if (C19111d.m78055c().m78058a().f70647R == 1) {
            String str2 = c19181aM78058a.f70662f ? "" : c19181aM78058a.f70649T;
            if (TextUtils.isEmpty(str2)) {
                str2 = this.f68218c;
            }
            if (TextUtils.isEmpty(str2) || TextUtils.equals(this.f68230o, str2)) {
                return false;
            }
            synchronized (this) {
                str = this.f68229n;
            }
            if (TextUtils.isEmpty(str) || !TextUtils.equals(str, str2)) {
                this.f68221f = str2;
                return true;
            }
            if (TextUtils.isEmpty(this.f68222g)) {
                this.f68222g = m77420a("omsdk_webview_injection_content.txt");
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C18453m m77418a() {
        if (f68215p == null) {
            synchronized (C18453m.class) {
                try {
                    if (f68215p == null) {
                        f68215p = new C18453m();
                    }
                } finally {
                }
            }
        }
        return f68215p;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m77420a(String str) {
        synchronized (this.f68226k) {
            String strM78357c = "";
            if (this.f68223h == null) {
                return "";
            }
            try {
                File file = new File(this.f68223h, str);
                if (file.exists() && file.canRead()) {
                    strM78357c = AbstractC19253q.m78357c(file);
                }
            } catch (Throwable unused) {
            }
            return strM78357c;
        }
    }
}
