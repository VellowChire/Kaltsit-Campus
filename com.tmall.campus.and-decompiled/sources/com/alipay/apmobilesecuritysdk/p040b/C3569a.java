package com.alipay.apmobilesecuritysdk.p040b;

import com.alipay.sdk.p048m.p056d0.C3674d;
import com.alipay.sdk.p048m.p092z.C3799a;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3569a {

    /* JADX INFO: renamed from: b */
    public static C3569a f4786b = new C3569a();

    /* JADX INFO: renamed from: a */
    public int f4787a = 0;

    /* JADX INFO: renamed from: a */
    public static C3569a m2229a() {
        return f4786b;
    }

    /* JADX INFO: renamed from: a */
    public static String m2230a(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m2231a(int i) {
        this.f4787a = i;
    }

    /* JADX INFO: renamed from: b */
    public final int m2232b() {
        return this.f4787a;
    }

    /* JADX INFO: renamed from: c */
    public final String m2233c() {
        String str;
        String strM2501a = C3674d.m2501a();
        if (C3799a.m3149b(strM2501a)) {
            return strM2501a;
        }
        int i = this.f4787a;
        if (i == 1) {
            str = "://mobilegw.stable.alipay.net/mgw.htm";
        } else {
            if (i == 2) {
                return "https://mobilegwpre.alipay.com/mgw.htm";
            }
            if (i == 3) {
                str = "://mobilegw-1-64.test.alipay.net/mgw.htm";
            } else {
                if (i != 4) {
                    return "https://mobilegw.alipay.com/mgw.htm";
                }
                str = "://mobilegw.aaa.alipay.net/mgw.htm";
            }
        }
        return m2230a("http", str);
    }
}
