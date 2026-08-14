package com.vivo.push.util;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.util.y */
/* JADX INFO: compiled from: SystemCache.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24087y implements InterfaceC24066d {

    /* JADX INFO: renamed from: a */
    private static final HashMap<String, Integer> f75847a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private static final HashMap<String, Long> f75848b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private static final HashMap<String, String> f75849c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private static C24087y f75850d;

    /* JADX INFO: renamed from: e */
    private Context f75851e;

    /* JADX INFO: renamed from: f */
    private InterfaceC24066d f75852f;

    /* JADX INFO: renamed from: g */
    private boolean f75853g;

    private C24087y(Context context) {
        this.f75853g = false;
        this.f75851e = context;
        this.f75853g = mo83601a(context);
        C24077o.m83645d("SystemCache", "init status is " + this.f75853g + ";  curCache is " + this.f75852f);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C24087y m83675b(Context context) {
        try {
            if (f75850d == null) {
                f75850d = new C24087y(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75850d;
    }

    /* JADX INFO: renamed from: a */
    public final void m83676a() {
        C24086x c24086x = new C24086x();
        if (c24086x.mo83601a(this.f75851e)) {
            c24086x.m83674a();
            C24077o.m83645d("SystemCache", "sp cache is cleared");
        }
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final boolean mo83601a(Context context) {
        C24084v c24084v = new C24084v();
        this.f75852f = c24084v;
        boolean zMo83601a = c24084v.mo83601a(context);
        if (!zMo83601a) {
            C24083u c24083u = new C24083u();
            this.f75852f = c24083u;
            zMo83601a = c24083u.mo83601a(context);
        }
        if (!zMo83601a) {
            C24086x c24086x = new C24086x();
            this.f75852f = c24086x;
            zMo83601a = c24086x.mo83601a(context);
        }
        if (!zMo83601a) {
            this.f75852f = null;
        }
        return zMo83601a;
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: a */
    public final String mo83600a(String str, String str2) {
        InterfaceC24066d interfaceC24066d;
        String str3 = f75849c.get(str);
        return (str3 != null || (interfaceC24066d = this.f75852f) == null) ? str3 : interfaceC24066d.mo83600a(str, str2);
    }

    @Override // com.vivo.push.util.InterfaceC24066d
    /* JADX INFO: renamed from: b */
    public final void mo83602b(String str, String str2) {
        InterfaceC24066d interfaceC24066d;
        f75849c.put(str, str2);
        if (!this.f75853g || (interfaceC24066d = this.f75852f) == null) {
            return;
        }
        interfaceC24066d.mo83602b(str, str2);
    }
}
