package com.huawei.updatesdk.p874b.p884h;

import android.content.Context;
import android.content.res.Resources;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.h.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12853c {

    /* JADX INFO: renamed from: a */
    private static String f54080a;

    /* JADX INFO: renamed from: b */
    private static Resources f54081b;

    /* JADX INFO: renamed from: a */
    public static int m57896a(Context context, String str) {
        return m57897a(context, str, "id");
    }

    /* JADX INFO: renamed from: a */
    private static int m57897a(Context context, String str, String str2) {
        if (f54081b == null) {
            f54081b = context.getResources();
        }
        return f54081b.getIdentifier(str, str2, m57898a(context));
    }

    /* JADX INFO: renamed from: a */
    private static String m57898a(Context context) {
        if (f54080a == null) {
            f54080a = context.getPackageName();
        }
        return f54080a;
    }

    /* JADX INFO: renamed from: b */
    public static int m57899b(Context context, String str) {
        return m57897a(context, str, DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    /* JADX INFO: renamed from: c */
    public static int m57900c(Context context, String str) {
        return m57897a(context, str, "string");
    }

    /* JADX INFO: renamed from: d */
    public static String m57901d(Context context, String str) {
        try {
            return context.getResources().getString(m57897a(context, str, "string"));
        } catch (Resources.NotFoundException unused) {
            C12793a.m57626a("UpdateSDK", "recource get error name: " + str);
            return "";
        }
    }
}
