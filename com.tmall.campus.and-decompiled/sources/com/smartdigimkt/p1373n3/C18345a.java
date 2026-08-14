package com.smartdigimkt.p1373n3;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.n3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18345a {

    /* JADX INFO: renamed from: d */
    public static volatile C18345a f67997d;

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f67998a;

    /* JADX INFO: renamed from: b */
    public String f67999b;

    /* JADX INFO: renamed from: c */
    public String f68000c;

    public C18345a(Context context) {
        this.f67998a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* JADX INFO: renamed from: a */
    public static C18345a m77359a(Context context) {
        if (f67997d == null) {
            synchronized (C18345a.class) {
                try {
                    if (f67997d == null) {
                        f67997d = new C18345a(context);
                    }
                } finally {
                }
            }
        }
        return f67997d;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77360a(JSONObject jSONObject) {
        String string;
        String string2;
        try {
            if (TextUtils.isEmpty(this.f67999b)) {
                SharedPreferences sharedPreferences = this.f67998a;
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString("IABTCF_TCString", "");
                } else {
                    string = "";
                }
                this.f67999b = string;
                SharedPreferences sharedPreferences2 = this.f67998a;
                if (sharedPreferences2 != null) {
                    string2 = sharedPreferences2.getString("IABTCF_AddtlConsent", "");
                } else {
                    string2 = "";
                }
                this.f68000c = string2;
            }
            if (!TextUtils.isEmpty(this.f67999b)) {
                jSONObject.put("tc_string", this.f67999b);
            }
            if (!TextUtils.isEmpty(this.f68000c)) {
                jSONObject.put("addtl_consent", this.f68000c);
            }
        } catch (Throwable unused) {
        }
    }
}
