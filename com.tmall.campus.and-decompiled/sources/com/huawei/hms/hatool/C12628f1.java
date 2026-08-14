package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: renamed from: com.huawei.hms.hatool.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12628f1 {

    /* JADX INFO: renamed from: b */
    public static C12628f1 f53298b;

    /* JADX INFO: renamed from: c */
    public static final Object f53299c = new Object();

    /* JADX INFO: renamed from: a */
    public Context f53300a;

    /* JADX INFO: renamed from: a */
    public static C12628f1 m56791a() {
        if (f53298b == null) {
            m56792b();
        }
        return f53298b;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m56792b() {
        if (f53298b == null) {
            f53298b = new C12628f1();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56793a(Context context) {
        synchronized (f53299c) {
            try {
                if (this.f53300a != null) {
                    C12672y.m57060f("hmsSdk", "DataManager already initialized.");
                    return;
                }
                this.f53300a = context;
                C12635i.m56831c().m56836b().m56898a(this.f53300a);
                C12635i.m56831c().m56836b().m56911g(context.getPackageName());
                C12671x0.m57034a().m57037a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56794a(String str) {
        C12672y.m57055c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f53300a;
        if (context == null) {
            C12672y.m57059e("hmsSdk", "sdk is not init");
        } else {
            C12635i.m56831c().m56836b().m56909f(C12657q0.m56972a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
        }
    }
}
