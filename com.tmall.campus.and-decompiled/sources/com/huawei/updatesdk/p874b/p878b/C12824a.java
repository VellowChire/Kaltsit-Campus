package com.huawei.updatesdk.p874b.p878b;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12824a {

    /* JADX INFO: renamed from: d */
    private static final Object f54031d = new Object();

    /* JADX INFO: renamed from: e */
    private static C12824a f54032e;

    /* JADX INFO: renamed from: a */
    private C12825b f54033a;

    /* JADX INFO: renamed from: b */
    private String f54034b;

    /* JADX INFO: renamed from: c */
    private boolean f54035c = false;

    private C12824a(Context context) {
        this.f54033a = C12825b.m57804a("DeviceSessionUpdateSDK_V1", context);
    }

    /* JADX INFO: renamed from: d */
    public static C12824a m57791d() {
        C12824a c12824a;
        synchronized (f54031d) {
            try {
                if (f54032e == null) {
                    f54032e = new C12824a(C12810a.m57717c().m57718a());
                }
                c12824a = f54032e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c12824a;
    }

    /* JADX INFO: renamed from: a */
    public String m57792a() {
        return this.f54034b;
    }

    /* JADX INFO: renamed from: a */
    public String m57793a(String str) {
        return this.f54033a.m57806a("updatesdk.lastAccountZone" + str, "");
    }

    /* JADX INFO: renamed from: a */
    public void m57794a(long j) {
        this.f54033a.m57808b("updatesdk.lastCheckDate", j);
    }

    /* JADX INFO: renamed from: a */
    public void m57795a(String str, long j) {
        this.f54033a.m57808b("updatesdk.lastInitAccountTime" + str, j);
    }

    /* JADX INFO: renamed from: a */
    public void m57796a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f54033a.m57809b(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public long m57797b() {
        return this.f54033a.m57805a("updatesdk.lastCheckDate", 0L);
    }

    /* JADX INFO: renamed from: b */
    public long m57798b(String str) {
        return this.f54033a.m57805a("updatesdk.lastInitAccountTime" + str, 0L);
    }

    /* JADX INFO: renamed from: b */
    public void m57799b(String str, String str2) {
        this.f54033a.m57809b("updatesdk.lastAccountZone" + str, str2);
    }

    /* JADX INFO: renamed from: c */
    public String m57800c(String str) {
        return TextUtils.isEmpty(str) ? "" : this.f54033a.m57806a(str, "");
    }

    /* JADX INFO: renamed from: c */
    public void m57801c() {
        if (this.f54035c) {
            return;
        }
        m57802d("updatesdk.sign.param");
        m57802d("updatesdk.signkey");
        m57802d("updatesdk.signtime");
        this.f54035c = true;
    }

    /* JADX INFO: renamed from: d */
    public void m57802d(String str) {
        this.f54033a.m57807a(str);
    }

    /* JADX INFO: renamed from: e */
    public void m57803e(String str) {
        this.f54034b = str;
    }
}
