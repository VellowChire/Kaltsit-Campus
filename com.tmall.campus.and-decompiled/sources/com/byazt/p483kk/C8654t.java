package com.byazt.p483kk;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.IllegalFormatException;

/* JADX INFO: renamed from: com.byazt.kk.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1569, 15})
public final class C8654t {
    /* JADX INFO: renamed from: vf */
    public static void m40036vf(Object obj) {
        m40037vf(obj, true, "Object can not be null.", "");
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m40037vf(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String strM40035vf = m40035vf(str, objArr);
        if (z) {
            throw new NullPointerException(strM40035vf);
        }
        C8651a.m40003dt("TTMediationSDK_ADAPTER", strM40035vf);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static String m40035vf(String str, Object... objArr) {
        String strValueOf = String.valueOf(str);
        try {
            return String.format(strValueOf, objArr);
        } catch (IllegalFormatException e) {
            C8651a.m40003dt("TTMediationSDK_ADAPTER", "MoPub preconditions had a format exception: " + e.getMessage());
            return strValueOf;
        }
    }
}
