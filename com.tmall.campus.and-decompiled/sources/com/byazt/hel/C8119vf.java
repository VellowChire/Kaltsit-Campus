package com.byazt.hel;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.hel.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 161, 16})
public class C8119vf {

    /* JADX INFO: renamed from: vf */
    public static Boolean f35096vf;

    /* JADX INFO: renamed from: vf */
    private static boolean m36516vf() {
        if (f35096vf == null) {
            try {
                MediationConstant.AdIsReadyStatus adIsReadyStatus = MediationConstant.AdIsReadyStatus.ADN_NO_READY_API;
                f35096vf = Boolean.TRUE;
            } catch (Throwable unused) {
                f35096vf = Boolean.FALSE;
            }
        }
        return f35096vf.booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static Integer m36515vf(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        try {
            if (m36516vf()) {
                if (obj == MediationConstant.AdIsReadyStatus.ADN_NO_READY_API) {
                    return 1;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_READY) {
                    return 2;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_EXPIRED) {
                    return 3;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_NOT_READY) {
                    return 4;
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return null;
    }
}
