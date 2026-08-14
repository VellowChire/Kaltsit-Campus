package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.service.C24457ar;

/* JADX INFO: renamed from: com.xiaomi.push.do */
/* JADX INFO: loaded from: classes8.dex */
public class C24256do {

    /* JADX INFO: renamed from: a */
    public static volatile C24256do f76325a;

    /* JADX INFO: renamed from: a */
    public Context f76326a;

    public C24256do(Context context) {
        this.f76326a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24256do m84438a(Context context) {
        if (f76325a == null) {
            synchronized (C24256do.class) {
                try {
                    if (f76325a == null) {
                        f76325a = new C24256do(context);
                    }
                } finally {
                }
            }
        }
        return f76325a;
    }

    /* JADX INFO: renamed from: a */
    public final int m84440a(int i) {
        return Math.max(60, i);
    }

    /* JADX INFO: renamed from: a */
    public void m84441a() {
        C24173aj.m84029a(this.f76326a).m84034a(new RunnableC24257dp(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m84442a(C24457ar c24457ar, C24173aj c24173aj, boolean z) {
        if (c24457ar.m86107a(EnumC24356hk.UploadSwitch.m85185a(), true)) {
            C24260ds c24260ds = new C24260ds(this.f76326a);
            if (z) {
                c24173aj.m84037a((C24173aj.a) c24260ds, m84440a(c24457ar.m86100a(EnumC24356hk.UploadFrequency.m85185a(), 86400)));
            } else {
                c24173aj.m84036a((C24173aj.a) c24260ds);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m84443a() {
        try {
            Context applicationContext = this.f76326a;
            if (!(applicationContext instanceof Application)) {
                applicationContext = applicationContext.getApplicationContext();
            }
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C24250di(this.f76326a, String.valueOf(System.currentTimeMillis() / 1000)));
            return true;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m84444b() {
        C24173aj c24173ajM84029a = C24173aj.m84029a(this.f76326a);
        C24457ar c24457arM86099a = C24457ar.m86099a(this.f76326a);
        SharedPreferences sharedPreferences = this.f76326a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", jCurrentTimeMillis);
        if (j == jCurrentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", jCurrentTimeMillis).commit();
        }
        if (Math.abs(jCurrentTimeMillis - j) < C5735bn.f21294e) {
            return;
        }
        m84442a(c24457arM86099a, c24173ajM84029a, false);
        if (c24457arM86099a.m86107a(EnumC24356hk.StorageCollectionSwitch.m85185a(), true)) {
            int iM84440a = m84440a(c24457arM86099a.m86100a(EnumC24356hk.StorageCollectionFrequency.m85185a(), 86400));
            c24173ajM84029a.m84038a(new C24259dr(this.f76326a, iM84440a), iM84440a, 0);
        }
        if (c24457arM86099a.m86107a(EnumC24356hk.ActivityTSSwitch.m85185a(), false)) {
            m84443a();
        }
        m84442a(c24457arM86099a, c24173ajM84029a, true);
    }
}
