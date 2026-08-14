package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24482bp;
import com.xiaomi.push.service.C24483bq;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.hd */
/* JADX INFO: loaded from: classes8.dex */
public class C24349hd {

    /* JADX INFO: renamed from: a */
    public static volatile C24349hd f76885a;

    /* JADX INFO: renamed from: a */
    public final Context f76886a;

    /* JADX INFO: renamed from: a */
    public Map<String, InterfaceC24350he> f76887a = new HashMap();

    public C24349hd(Context context) {
        this.f76886a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24349hd m85130a(Context context) {
        if (context == null) {
            AbstractC24090b.m83718d("[TinyDataManager]:mContext is null, TinyDataManager.getInstance(Context) failed.");
            return null;
        }
        if (f76885a == null) {
            synchronized (C24349hd.class) {
                try {
                    if (f76885a == null) {
                        f76885a = new C24349hd(context);
                    }
                } finally {
                }
            }
        }
        return f76885a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC24350he m85131a() {
        InterfaceC24350he interfaceC24350he = this.f76887a.get("UPLOADER_PUSH_CHANNEL");
        if (interfaceC24350he != null) {
            return interfaceC24350he;
        }
        InterfaceC24350he interfaceC24350he2 = this.f76887a.get("UPLOADER_HTTP");
        if (interfaceC24350he2 != null) {
            return interfaceC24350he2;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, InterfaceC24350he> m85132a() {
        return this.f76887a;
    }

    /* JADX INFO: renamed from: a */
    public void m85133a(InterfaceC24350he interfaceC24350he, String str) {
        if (interfaceC24350he == null) {
            AbstractC24090b.m83718d("[TinyDataManager]: please do not add null mUploader to TinyDataManager.");
        } else if (TextUtils.isEmpty(str)) {
            AbstractC24090b.m83718d("[TinyDataManager]: can not add a provider from unkown resource.");
        } else {
            m85132a().put(str, interfaceC24350he);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m85134a(C24355hj c24355hj, String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC24090b.m83710a("pkgName is null or empty, upload ClientUploadDataItem failed.");
            return false;
        }
        if (C24482bp.m86207a(c24355hj, false)) {
            return false;
        }
        if (TextUtils.isEmpty(c24355hj.m85172d())) {
            c24355hj.m85177f(C24482bp.m86204a());
        }
        c24355hj.m85179g(str);
        C24483bq.m86209a(this.f76886a, c24355hj);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85135a(String str, String str2, long j, String str3) {
        return m85136a(this.f76886a.getPackageName(), this.f76886a.getPackageName(), str, str2, j, str3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m85136a(String str, String str2, String str3, String str4, long j, String str5) {
        C24355hj c24355hj = new C24355hj();
        c24355hj.m85171d(str3);
        c24355hj.m85167c(str4);
        c24355hj.m85151a(j);
        c24355hj.m85163b(str5);
        c24355hj.m85154a(true);
        c24355hj.m85152a("push_sdk_channel");
        c24355hj.m85174e(str2);
        return m85134a(c24355hj, str);
    }
}
