package com.byazt.hel;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdLoadType;

/* JADX INFO: renamed from: com.byazt.hel.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 161, 80})
public class C8120w {

    /* JADX INFO: renamed from: vf */
    public static Boolean f35097vf;

    /* JADX INFO: renamed from: vf */
    private static boolean m36518vf() {
        if (f35097vf == null) {
            try {
                TTAdLoadType tTAdLoadType = TTAdLoadType.UNKNOWN;
                f35097vf = Boolean.TRUE;
            } catch (Throwable unused) {
                f35097vf = Boolean.FALSE;
            }
        }
        return f35097vf.booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static int m36517vf(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (m36518vf()) {
            try {
                if (TTAdLoadType.LOAD == obj) {
                    return 3;
                }
                if (TTAdLoadType.PRELOAD == obj) {
                    return 1;
                }
                TTAdLoadType tTAdLoadType = TTAdLoadType.UNKNOWN;
            } catch (Throwable unused) {
            }
        }
        return -1;
    }
}
