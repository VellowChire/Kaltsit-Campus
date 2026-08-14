package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.h */
/* JADX INFO: loaded from: classes5.dex */
public class C12996h {

    /* JADX INFO: renamed from: a */
    public static final String f54651a = "re_po_rt";

    /* JADX INFO: renamed from: e */
    private static C12996h f54652e;

    /* JADX INFO: renamed from: b */
    private SharedPreferences f54653b;

    /* JADX INFO: renamed from: c */
    private SharedPreferences.Editor f54654c;

    /* JADX INFO: renamed from: d */
    private Context f54655d;

    public C12996h(Context context, String str) {
        try {
            this.f54655d = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 4);
            this.f54653b = sharedPreferences;
            this.f54654c = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    public C12996h(Context context) {
        try {
            this.f54655d = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences("re_po_rt", 4);
            this.f54653b = sharedPreferences;
            this.f54654c = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C12996h m58591a(Context context, String str) {
        try {
            if (f54652e == null) {
                synchronized (C12996h.class) {
                    try {
                        if (f54652e == null) {
                            f54652e = new C12996h(context, str);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54652e;
    }

    /* JADX INFO: renamed from: a */
    public static C12996h m58590a() {
        return f54652e;
    }

    /* JADX INFO: renamed from: b */
    public Context m58602b() {
        return this.f54655d;
    }

    /* JADX INFO: renamed from: a */
    public void m58594a(Context context) {
        this.f54655d = context;
    }

    /* JADX INFO: renamed from: a */
    public void m58598a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f54654c.putString(str, str2);
            this.f54654c.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58599a(String str, String str2, boolean z) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            this.f54654c.putString(str, str2);
            if (z) {
                this.f54654c.apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58593a(String str) {
        return this.f54653b.getString(str, "");
    }

    /* JADX INFO: renamed from: a */
    public void m58595a(String str, int i) {
        try {
            this.f54654c.putInt(str, i);
            this.f54654c.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58596a(String str, int i, boolean z) {
        try {
            this.f54654c.putInt(str, i);
            if (z) {
                this.f54654c.apply();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public int m58600b(String str) {
        try {
            return this.f54653b.getInt(str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m58601b(String str, int i) {
        try {
            return this.f54653b.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m58603b(String str, String str2) {
        return this.f54653b.getString(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public String m58604b(String str, String str2, boolean z) {
        String strM58603b = m58603b(str, "");
        return !TextUtils.isEmpty(strM58603b) ? z ? C12950c.m58374b(strM58603b, 2) : strM58603b : str2;
    }

    /* JADX INFO: renamed from: c */
    public void m58609c(String str, String str2) {
        try {
            this.f54654c.putString(str, str2);
            this.f54654c.apply();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m58610c(String str, String str2, boolean z) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            if (z) {
                str2 = C12950c.m58375b(str2.getBytes(), 2);
            }
            this.f54654c.putString(str, str2);
            this.f54654c.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public int m58607c(String str, int i) {
        try {
            return this.f54653b.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m58606c(String str) {
        try {
            return this.f54653b.getInt(str, 0);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m58612d(String str, int i) {
        this.f54654c.putInt(str, i);
        this.f54654c.apply();
    }

    /* JADX INFO: renamed from: a */
    public long m58592a(String str, long j) {
        return this.f54653b.getLong(str, j);
    }

    /* JADX INFO: renamed from: d */
    public long m58611d(String str) {
        return this.f54653b.getLong(str, 0L);
    }

    /* JADX INFO: renamed from: b */
    public void m58605b(String str, long j) {
        this.f54654c.putLong(str, j);
        this.f54654c.apply();
    }

    /* JADX INFO: renamed from: e */
    public boolean m58613e(String str) {
        return this.f54653b.getBoolean(str, false);
    }

    /* JADX INFO: renamed from: a */
    public void m58597a(String str, Boolean bool) {
        this.f54654c.putBoolean(str, bool.booleanValue());
        this.f54654c.apply();
    }

    /* JADX INFO: renamed from: c */
    public void m58608c() {
        try {
            this.f54654c.apply();
        } catch (Throwable unused) {
        }
    }
}
