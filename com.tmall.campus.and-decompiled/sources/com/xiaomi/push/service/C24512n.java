package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C24204bn;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.service.n */
/* JADX INFO: loaded from: classes8.dex */
public class C24512n {

    /* JADX INFO: renamed from: a */
    public static C24512n f78127a;

    /* JADX INFO: renamed from: a */
    public Context f78128a;

    /* JADX INFO: renamed from: a */
    public List<String> f78129a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List<String> f78130b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List<String> f78131c = new ArrayList();

    public C24512n(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f78128a = applicationContext;
        if (applicationContext == null) {
            this.f78128a = context;
        }
        SharedPreferences sharedPreferences = this.f78128a.getSharedPreferences("mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(SymbolExpUtil.SYMBOL_COMMA)) {
            if (TextUtils.isEmpty(str)) {
                this.f78129a.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(SymbolExpUtil.SYMBOL_COMMA)) {
            if (!TextUtils.isEmpty(str2)) {
                this.f78130b.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(SymbolExpUtil.SYMBOL_COMMA)) {
            if (!TextUtils.isEmpty(str3)) {
                this.f78131c.add(str3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24512n m86292a(Context context) {
        if (f78127a == null) {
            f78127a = new C24512n(context);
        }
        return f78127a;
    }

    /* JADX INFO: renamed from: a */
    public void m86293a(String str) {
        synchronized (this.f78129a) {
            try {
                if (!this.f78129a.contains(str)) {
                    this.f78129a.add(str);
                    this.f78128a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C24204bn.m84196a(this.f78129a, SymbolExpUtil.SYMBOL_COMMA)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m86294a(String str) {
        boolean zContains;
        synchronized (this.f78129a) {
            zContains = this.f78129a.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: b */
    public void m86295b(String str) {
        synchronized (this.f78130b) {
            try {
                if (!this.f78130b.contains(str)) {
                    this.f78130b.add(str);
                    this.f78128a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C24204bn.m84196a(this.f78130b, SymbolExpUtil.SYMBOL_COMMA)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m86296b(String str) {
        boolean zContains;
        synchronized (this.f78130b) {
            zContains = this.f78130b.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: c */
    public void m86297c(String str) {
        synchronized (this.f78131c) {
            try {
                if (!this.f78131c.contains(str)) {
                    this.f78131c.add(str);
                    this.f78128a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C24204bn.m84196a(this.f78131c, SymbolExpUtil.SYMBOL_COMMA)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m86298c(String str) {
        boolean zContains;
        synchronized (this.f78131c) {
            zContains = this.f78131c.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: d */
    public void m86299d(String str) {
        synchronized (this.f78129a) {
            try {
                if (this.f78129a.contains(str)) {
                    this.f78129a.remove(str);
                    this.f78128a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C24204bn.m84196a(this.f78129a, SymbolExpUtil.SYMBOL_COMMA)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m86300e(String str) {
        synchronized (this.f78130b) {
            try {
                if (this.f78130b.contains(str)) {
                    this.f78130b.remove(str);
                    this.f78128a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C24204bn.m84196a(this.f78130b, SymbolExpUtil.SYMBOL_COMMA)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m86301f(String str) {
        synchronized (this.f78131c) {
            try {
                if (this.f78131c.contains(str)) {
                    this.f78131c.remove(str);
                    this.f78128a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C24204bn.m84196a(this.f78131c, SymbolExpUtil.SYMBOL_COMMA)).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
