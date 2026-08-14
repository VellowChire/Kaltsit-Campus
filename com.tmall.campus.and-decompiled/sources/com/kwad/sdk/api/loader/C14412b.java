package com.kwad.sdk.api.loader;

import android.annotation.SuppressLint;
import android.content.Context;
import com.anythink.core.common.p119f.C4581f;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.p1082a.AbstractRunnableC14397b;
import com.kwad.sdk.api.p1082a.C14396a;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14412b {
    /* JADX INFO: renamed from: c */
    public static void m66449c(final Context context, final SdkConfig sdkConfig) {
        C14396a.m66372a(new AbstractRunnableC14397b() { // from class: com.kwad.sdk.api.loader.b.1
            @Override // com.kwad.sdk.api.p1082a.AbstractRunnableC14397b
            public final void doTask() {
                C14412b.m66450c(context, C4581f.a.f12026a, sdkConfig.toJson());
            }
        });
    }

    @SuppressLint({"ApplySharedPref"})
    /* JADX INFO: renamed from: c */
    public static void m66450c(Context context, String str, String str2) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putString(str, str2).commit();
        } catch (Throwable unused) {
        }
    }

    public static String getString(Context context, String str) {
        return m66447b(context, str, "");
    }

    /* JADX INFO: renamed from: b */
    public static String m66447b(Context context, String str, String str2) {
        try {
            return context.getSharedPreferences("kssdk_api_pref", 0).getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* JADX INFO: renamed from: a */
    public static void m66445a(Context context, String str, boolean z) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putBoolean(str, z).commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m66448b(Context context, String str, boolean z) {
        try {
            return context.getSharedPreferences("kssdk_api_pref", 0).getBoolean(str, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* JADX INFO: renamed from: a */
    public static void m66444a(Context context, String str, long j) {
        try {
            context.getSharedPreferences("kssdk_api_pref", 0).edit().putLong(str, j).commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: r */
    public static long m66451r(Context context, String str) {
        return m66446b(context, str, 0L);
    }

    /* JADX INFO: renamed from: b */
    private static long m66446b(Context context, String str, long j) {
        try {
            return context.getSharedPreferences("kssdk_api_pref", 0).getLong(str, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
