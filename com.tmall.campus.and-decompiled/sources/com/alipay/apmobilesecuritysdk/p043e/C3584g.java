package com.alipay.apmobilesecuritysdk.p043e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.sdk.p048m.p052b0.C3655e;
import com.alipay.sdk.p048m.p091y.C3798c;
import com.alipay.sdk.p048m.p092z.C3799a;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3584g {
    /* JADX INFO: renamed from: a */
    public static synchronized String m2275a(Context context, String str) {
        String strM2470a = C3655e.m2470a(context, "openapi_file_pri", "openApi" + str, "");
        if (C3799a.m3146a(strM2470a)) {
            return "";
        }
        String strM3142b = C3798c.m3142b(C3798c.m3138a(), strM2470a);
        return C3799a.m3146a(strM3142b) ? "" : strM3142b;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2276a() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2277a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
        if (editorEdit != null) {
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m2278a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (editorEdit != null) {
                editorEdit.putString("openApi" + str, C3798c.m3139a(C3798c.m3138a(), str2));
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }
}
