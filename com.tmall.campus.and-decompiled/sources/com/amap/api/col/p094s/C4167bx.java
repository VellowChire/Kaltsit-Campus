package com.amap.api.col.p094s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.s.bx */
/* JADX INFO: compiled from: HttpsDecisionUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4167bx {

    /* JADX INFO: renamed from: a */
    public volatile b f8473a = new b(0);

    /* JADX INFO: renamed from: b */
    public C4201dd f8474b = new C4201dd("HttpsDecisionUtil");

    /* JADX INFO: renamed from: com.amap.api.col.s.bx$a */
    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static C4167bx f8475a = new C4167bx();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6081c() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C4167bx m6077a() {
        return a.f8475a;
    }

    /* JADX INFO: renamed from: a */
    public final void m6082a(Context context) {
        if (this.f8473a == null) {
            this.f8473a = new b((byte) 0);
        }
        this.f8473a.m6088a(C4201dd.m6347a(context, "open_common", "a3", true));
        this.f8473a.m6087a(context);
        C4184cn.m6237a(context).m6238a();
    }

    /* JADX INFO: renamed from: a */
    public final void m6084a(boolean z) {
        if (this.f8473a == null) {
            this.f8473a = new b((byte) 0);
        }
        this.f8473a.m6090b(z);
    }

    /* JADX INFO: renamed from: a */
    public final void m6083a(Context context, boolean z) {
        if (this.f8473a == null) {
            this.f8473a = new b((byte) 0);
        }
        m6080b(context, z);
        this.f8473a.m6088a(z);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6085b() {
        if (this.f8473a == null) {
            this.f8473a = new b((byte) 0);
        }
        return this.f8473a.m6089a();
    }

    /* JADX INFO: renamed from: b */
    public static void m6080b(Context context, boolean z) {
        SharedPreferences.Editor editorM6338a = C4201dd.m6338a(context, "open_common");
        C4201dd.m6346a(editorM6338a, "a3", z);
        C4201dd.m6341a(editorM6338a);
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bx$b */
    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f8476a;

        /* JADX INFO: renamed from: b */
        public int f8477b;

        /* JADX INFO: renamed from: c */
        public final boolean f8478c;

        /* JADX INFO: renamed from: d */
        public boolean f8479d;

        public b() {
            this.f8477b = 0;
            this.f8476a = true;
            this.f8478c = true;
            this.f8479d = false;
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m6087a(Context context) {
            if (context != null && this.f8477b <= 0) {
                this.f8477b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m6088a(boolean z) {
            this.f8476a = z;
        }

        /* JADX INFO: renamed from: b */
        public final void m6090b(boolean z) {
            this.f8479d = z;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m6089a() {
            int i;
            if (!this.f8479d) {
                boolean z = Build.VERSION.SDK_INT >= 28;
                boolean z2 = !this.f8476a || (i = this.f8477b) <= 0 || i >= 28;
                if (!z || !z2) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6078a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("https")) {
            return str;
        }
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.scheme("https");
            return builderBuildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m6086b(boolean z) {
        if (m6081c()) {
            return false;
        }
        return z || m6085b();
    }

    /* JADX INFO: renamed from: b */
    public static void m6079b(Context context) {
        m6080b(context, true);
    }
}
