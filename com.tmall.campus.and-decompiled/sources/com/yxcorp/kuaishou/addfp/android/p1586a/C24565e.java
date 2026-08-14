package com.yxcorp.kuaishou.addfp.android.p1586a;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.a.e */
/* JADX INFO: loaded from: classes8.dex */
public class C24565e {

    /* JADX INFO: renamed from: a */
    private SharedPreferences f78200a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.Editor f78201b;

    public C24565e(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("kscfg_outdfp", 0);
            this.f78200a = sharedPreferences;
            this.f78201b = sharedPreferences.edit();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86394a(String str) {
        this.f78201b.putString("kwtk", str);
        this.f78201b.commit();
    }

    /* JADX INFO: renamed from: a */
    public boolean m86395a() {
        return this.f78200a.getBoolean("xytk", true);
    }

    /* JADX INFO: renamed from: b */
    public String m86396b() {
        return this.f78200a.getString("kwtk", "");
    }
}
