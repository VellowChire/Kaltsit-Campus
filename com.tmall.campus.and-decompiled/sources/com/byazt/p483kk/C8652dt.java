package com.byazt.p483kk;

import android.text.TextUtils;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kk.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1569, 71})
public class C8652dt {
    /* JADX INFO: renamed from: vf */
    public static String m40012vf() {
        return "TTMediationSDK_";
    }

    /* JADX INFO: renamed from: vf */
    public static String m40014vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return m40012vf();
        }
        return "TTMediationSDK_" + str + "_";
    }

    /* JADX INFO: renamed from: vf */
    public static String m40013vf(C9709a c9709a) {
        if (c9709a == null || TextUtils.isEmpty(c9709a.m46629po())) {
            return m40012vf();
        }
        return "TTMediationSDK_" + c9709a.m46629po() + "_";
    }

    /* JADX INFO: renamed from: vf */
    public static String m40015vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return m40012vf();
        }
        if (TextUtils.isEmpty(str2)) {
            return m40014vf(str);
        }
        return "TTMediationSDK_" + str + "_" + str2 + "_";
    }

    /* JADX INFO: renamed from: a */
    public static String m40011a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return m40012vf();
        }
        if (TextUtils.isEmpty(str2)) {
            return m40014vf(str);
        }
        return "TTMediationSDK_" + str + "_" + str2 + "_";
    }
}
