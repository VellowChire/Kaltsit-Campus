package com.amap.api.col.p094s;

import android.content.Context;

/* JADX INFO: renamed from: com.amap.api.col.s.cn */
/* JADX INFO: compiled from: AdiuManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4184cn {

    /* JADX INFO: renamed from: a */
    public static C4184cn f8611a;

    /* JADX INFO: renamed from: b */
    public final Context f8612b;

    /* JADX INFO: renamed from: c */
    public final String f8613c = C4191cu.m6268a(C4174cd.m6167c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    public C4184cn(Context context) {
        this.f8612b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C4184cn m6237a(Context context) {
        if (f8611a == null) {
            synchronized (C4184cn.class) {
                try {
                    if (f8611a == null) {
                        f8611a = new C4184cn(context);
                    }
                } finally {
                }
            }
        }
        return f8611a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6238a() {
        try {
            if (C4165bv.m6026c() == null) {
                C4165bv.m6020a(C4188cr.m6255a());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6239a(String str) {
        C4185co.m6241a(this.f8612b).m6244a(this.f8613c);
        C4185co.m6241a(this.f8612b).m6246b(str);
    }
}
