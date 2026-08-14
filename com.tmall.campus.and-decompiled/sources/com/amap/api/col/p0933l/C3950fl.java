package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.3l.fl */
/* JADX INFO: compiled from: HttpsDecisionUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3950fl {

    /* JADX INFO: renamed from: a */
    public volatile b f6833a = new b(0);

    /* JADX INFO: renamed from: b */
    public C4001hi f6834b = new C4001hi("HttpsDecisionUtil");

    /* JADX INFO: renamed from: com.amap.api.col.3l.fl$a */
    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static C3950fl f6835a = new C3950fl();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4456c() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C3950fl m4452a() {
        return a.f6835a;
    }

    /* JADX INFO: renamed from: a */
    public final void m4457a(Context context) {
        if (this.f6833a == null) {
            this.f6833a = new b((byte) 0);
        }
        this.f6833a.m4462a(C4001hi.m4897a(context, "open_common", "a3", true));
        this.f6833a.m4461a(context);
        C3973gh.m4704a(context).m4705a();
    }

    /* JADX INFO: renamed from: a */
    public final void m4458a(Context context, boolean z) {
        if (this.f6833a == null) {
            this.f6833a = new b((byte) 0);
        }
        m4455b(context, z);
        this.f6833a.m4462a(z);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4460b() {
        if (this.f6833a == null) {
            this.f6833a = new b((byte) 0);
        }
        return this.f6833a.m4463a();
    }

    /* JADX INFO: renamed from: b */
    public static void m4455b(Context context, boolean z) {
        SharedPreferences.Editor editorM4888a = C4001hi.m4888a(context, "open_common");
        C4001hi.m4896a(editorM4888a, "a3", z);
        C4001hi.m4891a(editorM4888a);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fl$b */
    /* JADX INFO: compiled from: HttpsDecisionUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f6836a;

        /* JADX INFO: renamed from: b */
        public int f6837b;

        /* JADX INFO: renamed from: c */
        public final boolean f6838c;

        /* JADX INFO: renamed from: d */
        public boolean f6839d;

        public b() {
            this.f6837b = 0;
            this.f6836a = true;
            this.f6838c = true;
            this.f6839d = false;
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m4461a(Context context) {
            if (context != null && this.f6837b <= 0) {
                this.f6837b = context.getApplicationContext().getApplicationInfo().targetSdkVersion;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m4462a(boolean z) {
            this.f6836a = z;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m4463a() {
            int i;
            if (!this.f6839d) {
                boolean z = Build.VERSION.SDK_INT >= 28;
                boolean z2 = !this.f6836a || (i = this.f6837b) <= 0 || i >= 28;
                if (!z || !z2) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4453a(String str) {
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

    /* JADX INFO: renamed from: a */
    public final boolean m4459a(boolean z) {
        if (m4456c()) {
            return false;
        }
        return z || m4460b();
    }

    /* JADX INFO: renamed from: b */
    public static void m4454b(Context context) {
        m4455b(context, true);
    }
}
