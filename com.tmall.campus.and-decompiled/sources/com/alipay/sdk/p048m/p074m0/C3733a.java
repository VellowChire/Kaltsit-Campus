package com.alipay.sdk.p048m.p074m0;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.sdk.p048m.p072l0.C3729f;

/* JADX INFO: renamed from: com.alipay.sdk.m.m0.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3733a {

    /* JADX INFO: renamed from: a */
    public String f5350a;

    /* JADX INFO: renamed from: b */
    public SharedPreferences f5351b;

    /* JADX INFO: renamed from: c */
    public SharedPreferences.Editor f5352c = null;

    /* JADX INFO: renamed from: d */
    public Context f5353d;

    /* JADX INFO: renamed from: e */
    public boolean f5354e;

    public C3733a(Context context, String str, String str2, boolean z, boolean z2) {
        this.f5351b = null;
        this.f5354e = z2;
        this.f5350a = str2;
        this.f5353d = context;
        if (context != null) {
            this.f5351b = context.getSharedPreferences(str2, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m2728b() {
        SharedPreferences sharedPreferences;
        if (this.f5352c != null || (sharedPreferences = this.f5351b) == null) {
            return;
        }
        this.f5352c = sharedPreferences.edit();
    }

    /* JADX INFO: renamed from: a */
    public void m2730a(String str, String str2) {
        if (C3729f.m2673a(str) || str.equals("t")) {
            return;
        }
        m2728b();
        SharedPreferences.Editor editor = this.f5352c;
        if (editor != null) {
            editor.putString(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2732b(String str) {
        if (C3729f.m2673a(str) || str.equals("t")) {
            return;
        }
        m2728b();
        SharedPreferences.Editor editor = this.f5352c;
        if (editor != null) {
            editor.remove(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2731a() {
        boolean z;
        Context context;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.f5352c;
        if (editor == null) {
            z = true;
        } else {
            if (!this.f5354e && this.f5351b != null) {
                editor.putLong("t", jCurrentTimeMillis);
            }
            if (!this.f5352c.commit()) {
                z = false;
            }
        }
        if (this.f5351b != null && (context = this.f5353d) != null) {
            this.f5351b = context.getSharedPreferences(this.f5350a, 0);
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public String m2729a(String str) {
        SharedPreferences sharedPreferences = this.f5351b;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!C3729f.m2673a(string)) {
                return string;
            }
        }
        return "";
    }
}
