package com.anythink.core.common.p143j;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: renamed from: com.anythink.core.common.j.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4810b {

    /* JADX INFO: renamed from: f */
    private static volatile C4810b f14595f;

    /* JADX INFO: renamed from: a */
    SharedPreferences f14596a;

    /* JADX INFO: renamed from: b */
    final String f14597b = "IABTCF_PurposeConsents";

    /* JADX INFO: renamed from: c */
    final String f14598c = "IABTCF_TCString";

    /* JADX INFO: renamed from: d */
    final String f14599d = "IABTCF_AddtlConsent";

    /* JADX INFO: renamed from: e */
    final String f14600e = "IABTCF_VendorConsents";

    /* JADX INFO: renamed from: a */
    public static C4810b m11401a(Context context) {
        if (f14595f == null) {
            synchronized (C4810b.class) {
                try {
                    if (f14595f == null) {
                        f14595f = new C4810b(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f14595f;
    }

    private C4810b(Context context) {
        this.f14596a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* JADX INFO: renamed from: a */
    public final String m11402a() {
        SharedPreferences sharedPreferences = this.f14596a;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_PurposeConsents", "") : "";
    }

    /* JADX INFO: renamed from: b */
    public final String m11403b() {
        SharedPreferences sharedPreferences = this.f14596a;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_TCString", "") : "";
    }

    /* JADX INFO: renamed from: c */
    public final String m11404c() {
        SharedPreferences sharedPreferences = this.f14596a;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_AddtlConsent", "") : "";
    }

    /* JADX INFO: renamed from: d */
    public final String m11405d() {
        SharedPreferences sharedPreferences = this.f14596a;
        return sharedPreferences != null ? sharedPreferences.getString("IABTCF_VendorConsents", "") : "";
    }
}
