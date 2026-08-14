package com.huawei.updatesdk.p860a.p869b.p870a;

import android.content.Context;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12810a {

    /* JADX INFO: renamed from: b */
    private static final Object f53997b = new Object();

    /* JADX INFO: renamed from: c */
    private static C12810a f53998c;

    /* JADX INFO: renamed from: a */
    private Context f53999a;

    public C12810a(Context context) {
        this.f53999a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static void m57716a(Context context) {
        synchronized (f53997b) {
            try {
                if (f53998c == null) {
                    f53998c = new C12810a(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C12810a m57717c() {
        C12810a c12810a;
        synchronized (f53997b) {
            c12810a = f53998c;
        }
        return c12810a;
    }

    /* JADX INFO: renamed from: a */
    public Context m57718a() {
        return this.f53999a;
    }

    /* JADX INFO: renamed from: b */
    public String m57719b() {
        Context context = this.f53999a;
        return (context == null || context.getFilesDir() == null) ? "" : this.f53999a.getFilesDir().getAbsolutePath();
    }
}
