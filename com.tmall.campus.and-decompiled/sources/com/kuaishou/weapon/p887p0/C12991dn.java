package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.dn */
/* JADX INFO: loaded from: classes5.dex */
public class C12991dn {

    /* JADX INFO: renamed from: a */
    public static final String f54621a = "plc001_t_re";

    /* JADX INFO: renamed from: b */
    public static final String f54622b = "wlpauct2";

    /* JADX INFO: renamed from: c */
    public static final String f54623c = "plc001_pd_ptip_pi";

    /* JADX INFO: renamed from: d */
    public static final String f54624d = "wiipaot";

    /* JADX INFO: renamed from: e */
    public static final int f54625e = 1;

    /* JADX INFO: renamed from: f */
    public static final String f54626f = "a1_p_s_p_s";

    /* JADX INFO: renamed from: g */
    public static final String f54627g = "a1_p_s_p_s_c_b";

    /* JADX INFO: renamed from: j */
    private static C12991dn f54628j;

    /* JADX INFO: renamed from: h */
    private SharedPreferences f54629h;

    /* JADX INFO: renamed from: i */
    private SharedPreferences.Editor f54630i;

    /* JADX INFO: renamed from: a */
    public static synchronized C12991dn m58560a(Context context) {
        try {
            if (f54628j == null) {
                f54628j = new C12991dn(context);
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
        return f54628j;
    }

    /* JADX INFO: renamed from: a */
    public static C12991dn m58559a() {
        return f54628j;
    }

    private C12991dn(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(C12930bg.f54278r, 4);
            this.f54629h = sharedPreferences;
            this.f54630i = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public long m58562a(String str) {
        return this.f54629h.getLong(str, 0L);
    }

    /* JADX INFO: renamed from: a */
    public void m58565a(String str, long j, boolean z) {
        try {
            this.f54630i.putLong(str, j);
            if (z) {
                this.f54630i.apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public int m58561a(String str, int i) {
        try {
            return this.f54629h.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58564a(String str, int i, boolean z) {
        try {
            this.f54630i.putInt(str, i);
            if (z) {
                this.f54630i.apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m58568b(String str) {
        return this.f54629h.getBoolean(str, false);
    }

    /* JADX INFO: renamed from: a */
    public void m58566a(String str, Boolean bool, boolean z) {
        try {
            SharedPreferences.Editor editor = this.f54630i;
            if (editor != null) {
                editor.putBoolean(str, bool.booleanValue());
                if (z) {
                    this.f54630i.apply();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58563a(String str, String str2) {
        return this.f54629h.getString(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m58567b(String str, String str2) {
        try {
            this.f54630i.putString(str, str2);
            this.f54630i.apply();
        } catch (Exception unused) {
        }
    }
}
