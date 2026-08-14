package com.alipay.sdk.p048m.p072l0;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.alipay.sdk.m.l0.f */
/* JADX INFO: loaded from: classes2.dex */
public class C3729f {

    /* JADX INFO: renamed from: a */
    public static final Pattern f5257a = Pattern.compile("([\t\r\n])+");

    /* JADX INFO: renamed from: a */
    public static boolean m2673a(String str) {
        return str == null || str.length() <= 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m2672a(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i = 0;
        for (char c : str.toCharArray()) {
            i = (i * 31) + c;
        }
        return i;
    }
}
