package com.unionpay.utils;

import java.util.Locale;

/* JADX INFO: renamed from: com.unionpay.utils.k */
/* JADX INFO: loaded from: classes8.dex */
public class C23901k {

    /* JADX INFO: renamed from: f */
    private static C23901k f75490f;

    /* JADX INFO: renamed from: a */
    public String f75491a = "";

    /* JADX INFO: renamed from: b */
    public String f75492b = "";

    /* JADX INFO: renamed from: c */
    public String f75493c = "";

    /* JADX INFO: renamed from: d */
    public String f75494d = "";

    /* JADX INFO: renamed from: e */
    public String f75495e = "";

    /* JADX INFO: renamed from: a */
    public static C23901k m83307a() {
        if (f75490f == null) {
            f75490f = Locale.getDefault().toString().startsWith("zh") ? new C23902l() : new C23903m();
        }
        return f75490f;
    }
}
