package com.amap.api.col.p0933l;

import android.content.Context;

/* JADX INFO: renamed from: com.amap.api.col.3l.gh */
/* JADX INFO: compiled from: AdiuManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3973gh {

    /* JADX INFO: renamed from: a */
    public static C3973gh f7037a;

    /* JADX INFO: renamed from: b */
    public final Context f7038b;

    /* JADX INFO: renamed from: c */
    public final String f7039c = C3980go.m4735a(C3957fs.m4543c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    public C3973gh(Context context) {
        this.f7038b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C3973gh m4704a(Context context) {
        if (f7037a == null) {
            synchronized (C3973gh.class) {
                try {
                    if (f7037a == null) {
                        f7037a = new C3973gh(context);
                    }
                } finally {
                }
            }
        }
        return f7037a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4705a() {
        try {
            if (C3948fj.m4401c() == null) {
                C3948fj.m4393a(C3977gl.m4722a());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4706a(String str) {
        C3974gi.m4708a(this.f7038b).m4711a(this.f7039c);
        C3974gi.m4708a(this.f7038b).m4713b(str);
    }
}
