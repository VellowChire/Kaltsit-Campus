package com.byazt.uzl;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.uzl.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 870, 15})
public class C10298t {
    /* JADX INFO: renamed from: vf */
    public static boolean m50360vf() {
        String[] strArr = Build.SUPPORTED_ABIS;
        StringBuilder sb = new StringBuilder("abi-support: ");
        sb.append(strArr == null ? "null" : strArr.toString());
        C7565w.m32362vf(sb.toString());
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("arm64-v8a")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50358a() {
        return m50359t() && !m50360vf();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m50359t() {
        C7565w.m32349a("isOA8A: true");
        return true;
    }
}
