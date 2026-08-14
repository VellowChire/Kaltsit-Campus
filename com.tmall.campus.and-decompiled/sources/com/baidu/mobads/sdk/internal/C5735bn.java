package com.baidu.mobads.sdk.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bn */
/* JADX INFO: loaded from: classes2.dex */
public class C5735bn {

    /* JADX INFO: renamed from: a */
    public static final String f21290a = "mobads_builds";

    /* JADX INFO: renamed from: b */
    public static final String f21291b = "brand_period";

    /* JADX INFO: renamed from: c */
    public static final String f21292c = "version_period";

    /* JADX INFO: renamed from: d */
    public static final long f21293d = 604800000;

    /* JADX INFO: renamed from: e */
    public static final long f21294e = 172800000;

    /* JADX INFO: renamed from: f */
    public static final String f21295f = "sdk_int";

    /* JADX INFO: renamed from: g */
    public static final String f21296g = "sdk";

    /* JADX INFO: renamed from: h */
    public static final String f21297h = "release";

    /* JADX INFO: renamed from: i */
    public static final String f21298i = "model";

    /* JADX INFO: renamed from: j */
    public static final String f21299j = "brand";

    /* JADX INFO: renamed from: k */
    public static final String f21300k = "netopera";

    /* JADX INFO: renamed from: l */
    public static final String f21301l = "tags";

    /* JADX INFO: renamed from: m */
    private int f21302m;

    /* JADX INFO: renamed from: n */
    private String f21303n;

    /* JADX INFO: renamed from: o */
    private String f21304o;

    /* JADX INFO: renamed from: p */
    private String f21305p;

    /* JADX INFO: renamed from: q */
    private String f21306q;

    /* JADX INFO: renamed from: r */
    private String f21307r;

    /* JADX INFO: renamed from: s */
    private String f21308s;

    /* JADX INFO: renamed from: t */
    private Context f21309t;

    /* JADX INFO: renamed from: u */
    private SharedPreferences f21310u;

    private C5735bn() {
        this.f21302m = 0;
        this.f21303n = "";
        this.f21304o = "";
        this.f21305p = "";
        this.f21306q = "";
        this.f21307r = "";
        this.f21308s = "";
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bn$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C5735bn f21311a = new C5735bn();

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5735bn m18234a(Context context) {
        a.f21311a.m18247b(context);
        return a.f21311a;
    }

    /* JADX INFO: renamed from: b */
    public void m18247b(Context context) {
        if (this.f21309t != null || context == null) {
            if (a.f21311a == null) {
                C5724bc.m18168a(context);
                return;
            }
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f21309t = applicationContext;
        try {
            if (this.f21310u == null) {
                this.f21310u = applicationContext.getSharedPreferences(f21290a, 0);
                m18241h();
            }
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: h */
    private void m18241h() {
        m18242i();
        m18243j();
    }

    /* JADX INFO: renamed from: i */
    private void m18242i() {
        try {
            if (System.currentTimeMillis() > m18239b(f21291b).longValue()) {
                this.f21305p = Build.MODEL;
                this.f21306q = Build.BRAND;
                this.f21307r = ((TelephonyManager) this.f21309t.getSystemService("phone")).getNetworkOperator();
                this.f21308s = Build.TAGS;
                m18238a("model", this.f21305p);
                m18238a("brand", this.f21306q);
                m18238a(f21300k, this.f21307r);
                m18238a(f21301l, this.f21308s);
                m18237a(f21291b, Long.valueOf(System.currentTimeMillis() + 604800000));
            } else {
                this.f21305p = m18235a("model");
                this.f21306q = m18235a("brand");
                this.f21307r = m18235a(f21300k);
                this.f21308s = m18235a(f21301l);
            }
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    private void m18243j() {
        try {
            if (System.currentTimeMillis() > m18239b(f21292c).longValue()) {
                int i = Build.VERSION.SDK_INT;
                this.f21302m = i;
                this.f21303n = Build.VERSION.SDK;
                this.f21304o = Build.VERSION.RELEASE;
                m18236a(f21295f, i);
                m18238a("sdk", this.f21303n);
                m18238a("release", this.f21304o);
                m18237a(f21292c, Long.valueOf(System.currentTimeMillis() + f21294e));
            } else {
                this.f21302m = m18240c(f21295f);
                this.f21303n = m18235a("sdk");
                this.f21304o = m18235a("release");
            }
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public int m18245a() {
        if (this.f21302m == 0) {
            this.f21302m = Build.VERSION.SDK_INT;
        }
        return this.f21302m;
    }

    /* JADX INFO: renamed from: b */
    public String m18246b() {
        if (TextUtils.isEmpty(this.f21303n)) {
            this.f21303n = Build.VERSION.SDK;
        }
        return this.f21303n;
    }

    /* JADX INFO: renamed from: c */
    public String m18248c() {
        return this.f21304o;
    }

    /* JADX INFO: renamed from: d */
    public String m18249d() {
        return this.f21305p;
    }

    /* JADX INFO: renamed from: e */
    public String m18250e() {
        return this.f21306q;
    }

    /* JADX INFO: renamed from: f */
    public String m18251f() {
        return this.f21307r;
    }

    /* JADX INFO: renamed from: g */
    public String m18252g() {
        return this.f21308s;
    }

    /* JADX INFO: renamed from: k */
    private SharedPreferences.Editor m18244k() throws Exception {
        return this.f21310u.edit();
    }

    /* JADX INFO: renamed from: a */
    private String m18235a(String str) {
        try {
            return this.f21310u.getString(str, "");
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private Long m18239b(String str) {
        try {
            return Long.valueOf(this.f21310u.getLong(str, 0L));
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m18240c(String str) {
        try {
            return this.f21310u.getInt(str, 0);
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
            return 0;
        }
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    private void m18238a(String str, String str2) {
        try {
            SharedPreferences.Editor editorM18244k = m18244k();
            editorM18244k.putString(str, str2);
            editorM18244k.apply();
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
        }
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    private void m18237a(String str, Long l) {
        try {
            SharedPreferences.Editor editorM18244k = m18244k();
            editorM18244k.putLong(str, l.longValue());
            editorM18244k.apply();
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
        }
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    private void m18236a(String str, int i) {
        try {
            SharedPreferences.Editor editorM18244k = m18244k();
            editorM18244k.putInt(str, i);
            editorM18244k.apply();
        } catch (Throwable th) {
            C5743bv.m18291a().m18305c(th.getMessage());
        }
    }
}
