package com.amap.api.col.p0933l;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.gx */
/* JADX INFO: compiled from: CrashManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3989gx {

    /* JADX INFO: renamed from: a */
    public C3956fr f7141a;

    /* JADX INFO: renamed from: com.amap.api.col.3l.gx$a */
    /* JADX INFO: compiled from: CrashManager.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static Map<String, C3989gx> f7142a = new HashMap();
    }

    public C3989gx(C3956fr c3956fr) {
        this.f7141a = c3956fr;
    }

    /* JADX INFO: renamed from: a */
    public static C3989gx m4809a(C3956fr c3956fr) {
        if (a.f7142a.get(c3956fr.m4505a()) == null) {
            a.f7142a.put(c3956fr.m4505a(), new C3989gx(c3956fr));
        }
        return a.f7142a.get(c3956fr.m4505a());
    }

    /* JADX INFO: renamed from: a */
    public final void m4810a(Context context, boolean z, boolean z2) {
        C3993ha.m4859a(context, this.f7141a, "sckey", String.valueOf(z));
        if (z) {
            C3993ha.m4859a(context, this.f7141a, "scisf", String.valueOf(z2));
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4811a(Context context) {
        try {
            return Boolean.parseBoolean(C3993ha.m4858a(context, this.f7141a, "sckey"));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4812b(Context context) {
        try {
            return Boolean.parseBoolean(C3993ha.m4858a(context, this.f7141a, "scisf"));
        } catch (Throwable unused) {
            return true;
        }
    }
}
