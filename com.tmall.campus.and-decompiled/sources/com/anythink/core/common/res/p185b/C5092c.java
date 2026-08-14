package com.anythink.core.common.res.p185b;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.res.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5092c {

    /* JADX INFO: renamed from: a */
    private static volatile C5092c f16956a;

    /* JADX INFO: renamed from: b */
    private final Map<String, C5090a> f16957b = new HashMap();

    private C5092c() {
    }

    /* JADX INFO: renamed from: a */
    public static C5092c m13546a() {
        if (f16956a == null) {
            synchronized (C5092c.class) {
                try {
                    if (f16956a == null) {
                        f16956a = new C5092c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16956a;
    }

    /* JADX INFO: renamed from: b */
    private synchronized C5090a m13547b(String str) {
        C5090a c5090a = this.f16957b.get(str);
        if (c5090a != null) {
            return c5090a;
        }
        C5090a c5090a2 = new C5090a(str);
        this.f16957b.put(str, c5090a2);
        return c5090a2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m13550a(String str) {
        if (this.f16957b != null && !TextUtils.isEmpty(str)) {
            this.f16957b.remove(str);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m13548c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5090a c5090a = this.f16957b.get(str);
        if (c5090a != null) {
            c5090a.m13535e();
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m13549d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5090a c5090a = this.f16957b.get(str);
        if (c5090a != null) {
            c5090a.m13536f();
        }
    }
}
